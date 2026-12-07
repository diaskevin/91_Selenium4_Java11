# Chapter91 Selenium (Selenium 4 Java Maven using Java 11) 

This project demonstrates running legacy Java11 and a maven POM project with internet based 'dependency resolution'
    Another project demonstrates running using JAR files and artifactory for dependency resolution

Project Objectives
Identify Configuration for legacy java (YAML, pom, IntelliJ IDE settings)
Identify Convention for runner to run across both local and remote GitHub Actions environments

The goal of writing less boilerplate setup and reducing long-term maintenance
    VALIDATE COC extensibility (browser types and operating systems)
        Browser Types: Chrome, Edge, Firefox, Safari
            
Project Deliverables Include:
    VALIDATE extensibility of the designed COC of this project:
        Runtime execute over several browser types: Chrome, Edge, Firefox, Safari
        Baseline resource versions: Selenium Ch01 Legacy versions (Java, Selenium, JUnit and Hamcrest libraries)

## Convention
1) Internet on local machine:
        IntelliJ IDE (with Git Ignore)- See TIPS_IntelliJ
        Mavern for dependency resolution (POM.xml to baseline the project configuration)
2) Ch01 smoke regression tests 

### Configuration
1)   YAML
        runs-on: windows-latest
            java-version: '11'
               cache: maven
                    Install Chrome and ChromeDriver (stable)
                    Create chromedriver folder C:\qa\projectShare\resource\chromedriver
                    Copy ChromeDriver 

2)   POM.XML
            java version 11
                junit jupiter version 5.7.2
                junit vintage version 5.7.2
                junit platform version 1.7.2
                    maven-resources-plugin 3.3.1
                    maven-compiler-plugin  3.7.0
                    maven-surefire-plugin  3.2.5
                        org.seleniumhq.selenium
                        selenium-java    4.23.1
                            org.junit.jupiter
                                junit-jupiter-api
                                junit-jupiter-engine
                            org.junit.vintage</groupId>
                                junit-vintage-engine
                            org.junit.platform
                                junit-platform-launcher
                            org.hamcrest
                                hamcrest-core   1.3
                                hamcrest        2.2