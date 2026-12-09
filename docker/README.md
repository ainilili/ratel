English | [简体中文](README_CN.md)

1. [Install `docker`](https://docs.docker.com/install/linux/docker-ce/ubuntu/#install-using-the-convenience-script)
  ```
  curl -fsSL https://get.docker.com -o get-docker.sh
  sudo sh get-docker.sh
  ```
2. Client
  + Use the prebuilt client
    - Run the client with `docker`; it joins the public server `39.105.65.8` by default
      ```
      docker run --rm -it kebyn/ratel:client
      ```
      which is the same as
      ```
      docker run --rm -it kebyn/ratel:client -- 'java -jar *.jar -h 39.105.65.8'
      ```
    - Run the client with `docker` and join the public server `x.x.x.x`
      ```
      docker run --rm -it kebyn/ratel:client -- 'java -jar *.jar -h x.x.x.x'
      ```
  + Build the `docker` client yourself
    - Download and build
    ```
    git clone https://github.com/ainilili/ratel.git
    cd ratel/docker/client
    docker build -f Dockerfile -t ratel:client .
    ```
    - Run the client with `docker`; it joins the public server `39.105.65.8` by default
    ```
    docker run --rm -it ratel:client
    ```
    which is the same as
    ```
    docker run --rm -it ratel:client -- 'java -jar *.jar -h 39.105.65.8'
    ```
    - Run the client with `docker` and join the public server `x.x.x.x`
      ```
      docker run --rm -it kebyn/ratel:client -- 'java -jar *.jar -h x.x.x.x'
      ```
3. Server
  + Use the prebuilt server
    - Run the server with `docker` on port `1024`
      ```
      docker run --rm -d -p 1024:1024 kebyn/ratel:server
      ```
  + Build the `docker` server yourself
    - Download and build
    ```
    git clone https://github.com/ainilili/ratel.git
    cd ratel/docker/server
    docker build -f Dockerfile -t ratel:server .
    ```
    - Run the server with `docker`
    ```
    docker run --rm -d -p 1024:1024 ratel:server
    ```
    which is the same as
    ```
    docker run --rm -d -p 1024:1024 ratel:server -- 'java -jar *.jar -p 1024'
    ```
    > Make sure the server firewall allows port `1024` and no other app is using port `1024`.
