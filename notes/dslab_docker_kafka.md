| Commande                                  | Usage / Commentaire                                                                            |
| ----------------------------------------- | ---------------------------------------------------------------------------------------------- |
| `docker compose up -d`                    | Crée et démarre tous les services définis dans docker-compose.yml en arrière-plan (`-d`).      |
| `docker compose down`                     | Arrête tous les services du docker-compose et supprime les containers associés.                |
| `docker compose down -v`                  | Même chose + supprime tous les volumes définis → reset complet.                                |
| `docker compose pull`                     | Télécharge / met à jour les images définies dans le docker-compose.                            |
| `docker ps`                               | Liste tous les containers en cours d’exécution (ID, nom, ports…).                              |
| `docker ps -a`                            | Liste **tous** les containers, même arrêtés → utile pour détecter les conflits de nom.         |
| `docker rm -f <nom_du_container>`         | Supprime un container spécifique, `-f` force l’arrêt si nécessaire. Ex : `docker rm -f kafka`. |
| `docker container prune`                  | Supprime **tous les containers stoppés** → nettoyer facilement ton labo.                       |
| `docker images`                           | Liste toutes les images Docker sur ta machine avec tag et ID.                                  |
| `docker rmi <image>:<tag>`                | Supprime une image spécifique. ⚠️ Ne fonctionne pas si un container l’utilise encore.          |
| `docker exec -it <nom_du_container> bash` | Accède au terminal interactif du container → pour exécuter commandes Kafka.                    |
| `docker logs -f <nom_du_container>`       | Suivre les logs du container en temps réel (`-f = follow`).                                    |
| `docker restart <nom_du_container>`       | Redémarre un container existant → utile après modification de configs.                         |
| `docker inspect <nom_du_container>`       | Affiche tous les détails du container : IP, volumes, variables d’environnement…                |


# Labo Kafka – Étape Docker
1. docker compose up -d → lance le labo
2. docker compose down -v → clean complet
3. docker rm -f kafka kafka-ui → supprime les containers en conflit
4. docker volume rm demo_kafka_data → supprime les volumes Kafka
5. docker logs -f kafka