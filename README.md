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
1) yaml configuration 
    Local machine:
        ClassPath:
            Environmental Variable BIN
            Environmental Variable LIB
        Browser Driver Resources:
            Browser driver download (latest version) drivers directly on each local machine (i.e. ChromeDriver, EdgeDriver, GeckoDriver)
2) POM Version configuration baseline:
                  Tool Versions:
                       Selenium: 
                           selenium-java-4.23.1.zip (observe SeleniumHQ and not OpenQA libraries)   ???              
                       Mavern
                           maven-compiler-plugin 3.7.0
                           maven-surefire-plugin2.19.1
                       Junit5:
                              junit-jupiter...     5.7.2 jar's
                              junit-vintage...     5.7.2 jar's
                              junit-platform...    1.7.2 jar's
                       Hamcrest:
                              hamcrest-2.2 (1).jar
                              hamcrest-core-1.3.RC2.jar
                      Runtime Examples (Define in Ch03 ???):
                          Specifying browser type in a config file
                          Defining environment URLs
                          Setting timeout values
                          Declaring custom test execution suites
                          Configuring CI/CD pipeline parameters
   4) YAML
   5) Devices:
        Runtime infrastructure:
                VALIDATE HP_Laptop run.
                VALIDATE HP-Family run.
            WIP:        
                VALIDATE VM_run (JAM_5902_VM run- upgrade from Java8 to Java11)
                VALIDATE MAC run   
                VALIDATE Linux run   
        See Project file RESULT_runtimeDurations    


#### See Project Files
README.md
    TIPS:
        Convention and Configuration
        Browser Types
        Configure Host
        Device MAC
        GitHub
        Mavern
        IntelliJ
    REVIEW:
        MyGitHub_Chapters
        AI
        WIP
    RESULT:
        Runtime Durations
