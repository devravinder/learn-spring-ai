
# one time
# docker build --tag postgres-local .

docker run -d -p 5432:5432 --name postgres-local postgres-local


# postgresql://postgres:postgres@localhost:5432/postgres
# jdbc:postgresql://postgres:postgres@localhost:5432/postgres