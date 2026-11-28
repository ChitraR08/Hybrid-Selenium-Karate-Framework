
Feature: Product API Automation

  Background:
    * url 'https://dummyjson.com'

  Scenario: Get product details
    Given path '/products/1'
    When method GET
    Then status 200

    And match response.id == 1
    And match response.title == '#string'
    And match response.price == '#number'

    * print response

 

Scenario: Create a new post successfully

  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts'

  And request
    """
    {
      "title": "Karate Automation",
      "body": "Learning POST API using Karate Framework",
      "userId": 1
    }
    """

  When method POST
  Then status 201

  And match response.title == 'Karate Automation'
  And match response.body == 'Learning POST API using Karate Framework'
  And match response.userId == 1
  And match response.id == '#number'
  * print response  
  
  
  
Scenario: Update an existing post successfully

  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts', 1

  And request
    """
    {
      "id": 1,
      "title": "Updated Karate Automation",
      "body": "Learning PUT API using Karate Framework",
      "userId": 1
    }
    """

  When method PUT

  Then status 200

  And match response.id == 1
  And match response.title == 'Updated Karate Automation'
  And match response.body == 'Learning PUT API using Karate Framework'
  And match response.userId == 1
  * print response
  
  
  
Scenario: Delete an existing post successfully

  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts', 1

  When method DELETE

  Then status 200
  * print response
  
  
  
Scenario: Create a post with request headers
  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts'
  And header Content-Type = 'application/json'
  And header Accept = 'application/json'
  And request
    """
    {
      "title": "Karate Header Testing",
      "body": "Learning API headers",
      "userId": 1
    }
    """
  When method POST
  Then status 201
  And match response.title == 'Karate Header Testing'
  And match response.userId == 1
  
  
  
Scenario: Get posts using multiple query parameters
  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts'
  And params { userId: 1, id: 1 }
  When method GET
  Then status 200
  And match response[0].id == 1
  And match response[0].userId == 1
  And match response == '#[1]'
  
  
  
Scenario: Validate response data types
  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts', 1
  When method GET
  Then status 200
  And match response.id == '#number'
  And match response.userId == '#number'
  And match response.title == '#string'
  And match response.body == '#string'
  * print response
  
  
Scenario: Validate complete response structure
  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts', 1
  When method GET
  Then status 200
  And match response ==
    """
    {
      userId: '#number',
      id: '#number',
      title: '#string',
      body: '#string'
    }
    """
    And match response.title == '#present'
  And match response.body == '#notnull'
  * print response
  
  
  
Scenario: Validate API response using reusable JSON schema
  Given url 'https://jsonplaceholder.typicode.com'
  And path 'posts', 1
  When method GET
  Then status 200
  And match response == read('post-schema.json')
  * print response