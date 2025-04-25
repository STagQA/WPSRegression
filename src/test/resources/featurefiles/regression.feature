Feature: Happy path scenarios

  @SC001 @Regression
  Scenario:To generate /create Non-Billable Work Order under 500.
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","CWR - Cushman & Wakefield Reactive","000000 - Whole Estate","- Whole Estate - 000000-000","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User issue quote of <500 pounds
    And User approve the Quote
    And On Lognote Page user check WO status as "L2 Asset Team Quote Review"
    Then User Generate Lognote for "L2 Asset Team Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And On Lognote Page user check WO status as "L4 Quote Approval Required"
    Then User Generate Lognote for "L4 Quote Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select reposiratory as "Cushman & Wakefield"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    #And User click on Financials Tab
    #And User fills Actual Stock as "100" and Actual labour as "100"
    #And User Click on Financial Save Button
    #And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    Then Click On Mark Work Order As Complete
    And User click on LogNote Tab
    And User click on GeneralTab
    And Verify status as "Status: HISTORY-COMPLETE"

  @SC002 @Temp
  Scenario:To generate/Create 100%-Billable Work Order
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","CWR - Cushman & Wakefield Reactive","000000 - Whole Estate","- Whole Estate - 000000-000","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
    Then User Generate Lognote for "L1 Quote Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab