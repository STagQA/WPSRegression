Feature:WPS Test cases

  @WPS001
  Scenario Outline:WPS testing demo
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620752 - London Caxton House Tothill Street","0 - Whole Building - 620752-000","Email - Other" credentials
    And User click on LognotesTab and check WO status and verify it is "Assigned"
    And User click on GeneralTab
    And User set WO status as "Acknowledged"
    And User click on LognotesTab and check WO status and verify it is "Acknowledged"
    And User create billable quote requested by "KBR Incidents Mailbox"
    And issue quote with  estimated labour "120" estimated material "20" and estimated time"02" hours and "00" minutes
    And User issue the Quote
    And User close the Quote window
    And User click on LogNote Tab
    And User Generate Lognote for "All Estimated Costs Provided"
    And User make comment as "All Estimated Costs Provided testing SP"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LognotesTab and check WO status and verify it is "WO Approved to Proceed"
    And User click on GeneralTab
    And User set WO status as "Arrived"
    And User click on LognotesTab and check WO status and verify it is "Arrived"
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User click on LognotesTab and check WO status and verify it is "Work Complete on Site"
    And User click on Documents Tab
    And User fill WO details as "<Problem>" class as "Photographs" and Sub class as "Pre-Work Photo"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User click on Documents Tab
    And User fill WO details as "<Problem>" class as "Photographs" and Sub class as "Post-Work Photo"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on Financials Tab
    And User fills Actual Stock as "20" and Actual labour as "120"
    And User fills Actual time as "02" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LogNote Tab
    And User click on LognotesTab and check WO status and verify it is "AFP Review"
    And User Switch to AFP invoice module software
    And User verify it is on AFPPreapproveTab
    And User select AFP catagory as "<AFPCatagory>"
    And User click on subcatagory and choose as "Variable"
    And User filter the work order
    And User verify intended WO is filtered and displayed
    And User close the AFP Module
    Examples:
      |Problem|Contractor  |Repository|ComDocClass|ComDocSubClass|AFPCatagory|
      |Pest Control - Remove Live Mice / Rat / Bird |ISSR - TFM Reactive, Remedial and Scheduled|ISS Mediclean Ltd|Completion Certificates|Completion Certificate|Variable|


    @WPSTemp
    Scenario Outline:To chech Lognote comment writing
      Given User lands on MainPage
      When User click on Work Order Management Tab
      And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620752 - London Caxton House Tothill Street","0 - Whole Building - 620752-000","Email - Other" credentials
      And User click on Financials Tab
      And User fills Actual Stock as "120" and Actual labour as "20"
      And User fills Actual time as "02" hours and "00" minutes
      And User Click on Financial Save Button
      And User click on GeneralTab
      Examples:
        |Problem|Contractor  |Repository|ComDocClass|ComDocSubClass|AFPCatagory|
        |Pest Control - Remove Live Mice / Rat / Bird |ISSR - TFM Reactive, Remedial and Scheduled|Mitie - Invalid Documents|Completion Certificates|Completion Certificate|Variable|
