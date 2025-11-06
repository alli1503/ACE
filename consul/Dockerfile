FROM hashicorp/consul:1.21.5
WORKDIR /usr/src/consul
ENV CONSUL_HTTP_ADDR=consul:8500
ENTRYPOINT ["consul", "agent", "-dev", "-client=0.0.0.0"]