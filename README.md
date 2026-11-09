
http://localhost:8080/

docker compose up -d --wait

java -jar target/pretmatos-0.0.1-SNAPSHOT.jar --spring.profiles.active=oracle

SPRING_PROFILES_ACTIVE=oracle PRETMATOS_EMPRUNTS_DUREE_MAX_JOURS=5 java -jar target/pretmatos-0.0.1-SNAPSHOT.jar
