./gradlew war
../glassfish7/bin/asadmin start-domain domain1
../glassfish7/bin/asadmin deploy --force=true --contextroot / build/libs/ROOT.war
../glassfish7/bin/asadmin restart-domain domain1
