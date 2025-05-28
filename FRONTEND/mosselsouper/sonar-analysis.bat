@echo off
echo Running SonarQube analysis for frontend...

sonar-scanner ^
  -Dsonar.projectKey=2425-REPO-AON01-develop-frontend ^
  -Dsonar.projectName=2425-REPO-AON01-develop-frontend ^
  -Dsonar.sources=. ^
  -Dsonar.host.url=http://136.144.209.114 ^
  -Dsonar.login=squ_ae0bc8089bc4d3faddd00b2246e3aa1025717dce ^
  -Dsonar.scm.exclusions.disabled=true

echo Done!
pause
 