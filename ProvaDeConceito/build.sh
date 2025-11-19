cd frontend/detetives_do_sapiens
npm run build
cd ../../backend
cp -r ../frontend/detetives_do_sapiens/dist/* src/main/webapp/
./gradlew clean bootWar