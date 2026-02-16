Feature:WPS Test cases

  @WPS
  Scenario Outline:WPS testing demo
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620380 - Chelmsley Wood JCP","0 - Whole Building - 620380-000","Email - Other" credentials
    And User click on LognotesTab and check WO status and verify it is "Assigned"
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User Refresh Work order
    And User click on Documents Tab
    And User click on GeneralTab
    And User set WO status as "AFP Review"
    And User click on LognotesTab and check WO status and verify it is "AFP Review"
    And User click on Documents Tab
    And User fill WO details as "<Problem>" class as "<ComDocClass>" and Sub class as "<ComDocSubClass>"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
#    Then User Switch to AFP invoice module software
#    And User verify it is on AFPPreapproveTab
#    And User click on contactGroupId and select option as "<contactGroupID>"
#    And User select AFP catagory as "<AFPCatagory>"
    Examples:
      |Problem|Contractor  |Repository|ComDocClass|ComDocSubClass|
      |In Hours Additional Guard - DWP Request|MFMR - MG Reactive, Remedial and Scheduled|Mitie - Invalid Documents|Completion Certificates|Completion Certificate|