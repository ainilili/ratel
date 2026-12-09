[toc]

English | [简体中文](PROTOCO_CN.md)

# Ratel-Client Development Guide
## Introduction
### What is Ratel
[Ratel](https://github.com/ainilili/ratel) lets you play Dou Dizhu (Fight the Landlord) in the command line. A small jar runs in any terminal with a JVM, and it supports both player-vs-player and player-vs-robot games. Enjoy your free time!

Ratel is written in Java. It uses the [Netty 4.x](https://github.com/netty/netty) network framework with the [protobuf](https://github.com/protocolbuffers/protobuf) data protocol, and many clients can play at the same time.

### Extending Ratel-Client
Ratel has a reactive architecture and communicates through event codes. Ratel-Client can be ported to other platforms: in other words, a Ratel-Client can be written in any backend language!

Before writing a Ratel-Client, you should know:
- The Ratel server-client network protocol is ``TCP/IP``.
- The Ratel server-client data protocol is [protobuf](https://github.com/protocolbuffers/protobuf).
- Ratel is event-driven; the client links each step together.
- All of Ratel's text is shown by the client.

## Integration
### Design your client
You can rewrite the Ratel client in any backend language. The default Ratel client is written in Java. If you want to rewrite it in another language, here is the architecture we recommend:
![](https://user-gold-cdn.xitu.io/2018/11/17/16720fa649dfaea0?w=898&h=500&f=png&s=33655)

This architecture handles events well. You can design an abstract ``Event-Listener`` interface, then write one implementation for each ``CODE`` to handle its response data. As a simple example, here is pseudocode for how we show the pokers:
```
1. Decode the server response ->

decode(msg)

2. The decoded data ->

ClientData{
    String code;
    String data;
}

3. Find the EventListener for the code ->

showPokersEventListener = Map<code, EventListener>.get(code)

4. Handle the response data ->

showPokersEventListener.call(server, data){
    show(data);
    server.write(msg);
}
```
The above is only the simple ``Server-Client`` flow. Sometimes there is also a ``Client-Client`` flow, for example the client's options panel: when we switch from layer A to layer B and then go back from B to A, a ``Client-Client`` interaction is needed.

Most interactions are ``Server-Client``. On the other hand, the client mostly handles and shows the data the server returns, and does very little real business logic. As long as the client has a rich enough set of events, its flow stays fully flexible. That is why the Ratel client has several times more response events than the server, and why the client architecture must be flexible enough to support these two flows:
- Server-Client-Server
- Server-Client-Client-Server

Then on to the next step!
### Define data entities
To carry the data exchanged between client and server, we need two classes that hold the encoded and decoded data. Note that the client and server use the same structure, made of three fields: ``CODE``, ``DATA`` and ``INFO``:
- CODE - the event
- DATA - the data passed
- INFO - extra info (not used yet)

Data is encoded with ``Protobuf`` serialization. See the reference files [here](https://github.com/ainilili/ratel/tree/master/protoc-resource).

### Protocol
Once you are ready, you can implement the client's logic with the protocol below!

#### Client events
##### Connected event
 - ``CODE`` - CODE_CLIENT_CONNECT
 - ``TYPE`` - TEXT
 - ``DATA`` - the ID assigned to the client

##### Exit room event
 - ``CODE`` - CODE_CLIENT_EXIT
 - ``TYPE`` - JSON
 - ``DATA`` - as follows

Field | Meaning
---|---
roomId | Room ID
exitClientId | ID of the player who exited
exitClientNickname | Nickname of the player who exited

Example data:
```
{"roomId":14,"exitClientId":64330,"exitClientNickname":"nico"}
```

##### Client kicked event
 - ``CODE`` - CODE_CLIENT_KICK
 - ``TYPE`` - Text
 - ``DATA`` - NULL

##### Set nickname event
 - ``CODE`` - CODE_CLIENT_NICKNAME_SET
 - ``TYPE`` - JSON
 - ``DATA`` - as follows

Field | Meaning
---|---
invalidLength | The allowed length; returned when the nickname is longer than 10 bytes

Example data:
```
{"invalidLength":10}
```

##### Landlord election - landlord chosen event
 - ``CODE`` - CODE_GAME_LANDLORD_CONFIRM
 - ``TYPE`` - JSON
 - ``DATA`` - as follows

Field | Meaning
---|---
roomId | Room ID
roomOwner | Nickname of the room owner
roomClientCount | Number of players in the room
landlordNickname | Landlord's nickname
landlordId | Landlord's ID
additionalPokers | The three extra cards

Example data:
```
{"roomId":14,"roomOwner":"nico","roomClientCount":3,"landlordNickname":"robot_2","landlordId":-8,"additionalPokers":[{"level":"LEVEL_5","type":"DIAMOND"},{"level":"LEVEL_6","type":"CLUB"},{"level":"LEVEL_A","type":"DIAMOND"}]}
```

##### Landlord election - nobody bid event
 - ``CODE`` - CODE_GAME_LANDLORD_CYCLE
 - ``TYPE`` - TEXT
 - ``DATA`` - NULL

TIP: after this event, the restart game event follows right away.

##### Landlord election - bid decision event
 - ``CODE`` - CODE_GAME_LANDLORD_ELECT
 - ``TYPE`` - JSON
 - ``DATA`` - as follows

Field | Meaning
---|---
roomId | Room ID
roomOwner | Nickname of the room owner
roomClientCount | Number of players in the room
preClientNickname | Nickname of the previous client
nextClientNickname | Nickname of the next client
nextClientId | ID of the next client

Example data:
```
{"roomId":14,"roomOwner":"nico","roomClientCount":3,"preClientNickname":"nico1","nextClientNickname":"nico2","nextClientId":2}
```

##### Game over event
 - ``CODE`` - CODE_GAME_OVER
 - ``TYPE`` - JSON
 - ``DATA`` - as follows

Field | Meaning
---|---
winnerNickname | Winner's nickname
winnerType | Winner's type (landlord or peasant)

Example data:
```
{"winnerNickname":"nico","winnerType":"LANDLORD?PEASANT"}
```
