Feature: Hello

  Scenario: basic ping
    Given url 'https://httpbin.org/get'
    When method get
    Then status 200
mvn test