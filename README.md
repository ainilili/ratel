# Ratel

English | [简体中文](README_CN.md)

[![GitHub forks](https://img.shields.io/github/forks/ainilili/ratel?style=flat-square)](https://github.com/ainilili/ratel/network)
![GitHub release (latest by date)](https://img.shields.io/github/v/release/ainilili/ratel?style=flat-square)
![GitHub all releases](https://img.shields.io/github/downloads/ainilili/ratel/total?logo=spring&style=flat-square)
[![GitHub stars](https://img.shields.io/github/stars/ainilili/ratel?logo=java&style=flat-square)](https://github.com/ainilili/ratel/stargazers)
[![GitHub license](https://img.shields.io/github/license/ainilili/ratel?logo=apache&style=flat-square)](https://github.com/ainilili/ratel/blob/master/LICENSE)
![Build ratel(Java with Maven)](https://github.com/ainilili/ratel/workflows/Build%20ratel(Java%20with%20Maven)/badge.svg?branch=master)
![Docker Image Version (latest by date)](https://img.shields.io/docker/v/kebyn/ratel?label=Docker&logo=docker&style=flat-square)

# This project is no longer maintained. Try the [👉 new version](https://github.com/ratel-online/server): it supports wildcard (laizi) mode and Texas Hold'em, adds turn timeouts, and faithfully recreates Happy Landlords. [Play online](http://ratel.isnico.com/)

## Introduction
A command-line Dou Dizhu (Fight the Landlord) card game built on Netty, made for slacking off at work~

## Installation
First download and build it. Make sure Maven and a JRE are installed:
```powershell
git clone https://github.com/ainilili/ratel.git
cd ratel
mvn install package
```
Then run the jars in the ``target`` folders of ``landlords-server`` and ``landlords-client``:
```powershell
java -jar landlords-server/target/landlords-server-#{version}.jar -p 1024
java -jar landlords-client/target/landlords-client-#{version}.jar -p 1024 -h 127.0.0.1
```
You can also run the client on its own. It fetches the public servers from the [Serverlist](https://github.com/ainilili/ratel/blob/master/serverlist.json):
```powershell
java -jar landlords-client/target/landlords-client-#{version}.jar
```
**Note:** replace ``#{version}`` with the version you are running!

To run it with Docker, see [docker/README.md](docker/README.md).

## How to play
Play online: [here](http://ratel.isnico.com)

![demo](demo.gif)

### Card rules
All cards:
```
┌──┐──┐──┐──┐──┐──┐──┐──┐──┐──┐──┐──┐──┐──┐──┐
│3 |4 |5 |6 |7 |8 |9 |10|J |Q |K |A |2 |S |X |
│♦ |♦ |♦ |♦ |♦ |♦ |♦ |♦ |♦ |♦ |♦ |♦ |♦ |  |  |
└──┘──┘──┘──┘──┘──┘──┘──┘──┘──┘──┘──┘──┘──┘──┘
```
Examples:
 - Rocket (both jokers): ``sx``
 - Straight: ``34567``
 - Three with one: ``3334``
 - Airplane: ``333444a2``
 - Single 10: ``0`` or ``t``
 - Single A: ``a`` or ``1``
 - Longest straight: ``34567890jqka``
 - Pass: ``pass`` or ``p``
 - Exit: ``exit`` or ``e``
 - [More](https://en.wikipedia.org/wiki/Dou_dizhu)

#### Supported protocols
 - TCP
 - WebSocket

The WebSocket address is ``ws://host:port/ratel``. The WebSocket port is the TCP port plus 1 (if the TCP port is 1024, the WebSocket port is 1025).

## Slacking club
QQ group ``699640715``. Slack off once and it feels great; slack off forever and it feels great forever!

## Ecosystem
 - [go-ratel-client](https://github.com/ZuoFuhong/go-ratel)
 - [javafx-ratel-client](https://github.com/marmot-z/javafx-ratel-client)
 - [javascript-ratel-client](https://github.com/marmot-z/js-ratel-client)
 - Writing your own client? See the [client protocol](PROTOCOL.md).

## Tutorials (in Chinese)
 - [A look at Ratel](https://github.com/HelloGitHub-Team/Article/blob/master/contents/Java/landlords/content.md)
 - [Ratel gameplay video](https://www.bilibili.com/video/av97603585)

## Changelog
 - [Changelog](https://github.com/ainilili/ratel/blob/master/UPDATE.md)

## Roadmap
 - Support harder robots

## More
 - [Serverlist.json](https://github.com/ainilili/ratel/blob/master/serverlist.json) is the current server list. If your server runs the latest server version and you want to share it, send us a PR!
 - Code contributions are very welcome as a ``PR``; we will merge good code.
 - If you find a ``bug``, please open an ``issue``.
 - Clients in other languages are welcome.
 - To contact us, email ``ainililia@163.com``.
