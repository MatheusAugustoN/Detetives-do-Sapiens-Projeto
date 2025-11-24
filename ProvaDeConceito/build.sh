#!/bin/bash

echo "INICIANDO BUILD DO DETETIVES DO SAPIENS"

cd frontend/detetives_do_sapiens
rm -rf dist/
rm -rf node_modules/.vite/
npm run build
if [ ! -d "dist" ]; then
  echo "❌ ERRO: A pasta 'dist' não foi gerada. O build do frontend falhou."
  exit 1
fi
cd ../../backend
#rm -rf src/main/resources/static/*
rm -rf src/main/webapp/*
cp -r ../frontend/detetives_do_sapiens/dist/* src/main/resources/static/
./gradlew clean bootWar

echo "BUILD CONCLUÍDO COM SUCESSO!"
