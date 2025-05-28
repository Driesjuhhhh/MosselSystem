@echo off
echo Running SonarQube analysis...

mvn sonar:sonar ^
  -Dsonar.projectKey=2425-REPO-AON01-develop-backend ^
  -Dsonar.projectName=2425-REPO-AON01-develop-backend ^
  -Dsonar.host.url=http://136.144.209.114 ^
  -Dsonar.login=squ_ae0bc8089bc4d3faddd00b2246e3aa1025717dce ^
  -Dsonar.scm.exclusions.disabled=true ^
  -Dsonar.language=java

echo Done!
pause
 