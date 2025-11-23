Feature: Post Request Feature


    Scenario: Perform a Post Request and Validate the Response
        Given Set the base url
        When Perform the Post request to the resource path
        Then Check the status code is 200
        And Validate the response body
        