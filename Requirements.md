
## Requirements

- [x] 1. Use multiple services, that fulfill different functionality and communicate with each
other
- [x] 2. At least two of the services communicate using synchronous communication (for
example, direct REST calls between two services).
- [x] 3. At least two of the services communicate using asynchronous communication (for
example, using Message Queue). 
- [x] 4. Each service has a clear structure and functionality.
- [x] 5. The architecture of the project is consistent with the documentation. (All services are
described in the architecture, they can be found in the project, their functionality, structure,
interactions are documented.
- [x] 6. The project can be deployed as a group of Docker containers.
- [x] 7. The project uses a unique access point, that handled calls and routes them to appropriate
services – Gateway
- [x] 8. The project uses a unique access point that, in addition to routing calls, also does load
balancing
- [x] 9. The project has a means of centrally controlling the health of running services – health
check - partially done
- [x] 10. The project, and all services and necessary components, can be started via docker
compose (using the command ‘docker compose up’). The project is ready for integration into
a CI/CD pipeline.
- [x] 11. The project has a means of centrally controlling configurations for the services – for
example, using Consul
- [x] 12. The project can be deployed with multiple instances of relevant services of the
services.
                                                                             
