<?xml version="1.0" encoding="UTF-8"?>
<WebElementEntity>
   <description></description>
   <name>body_Auto Bank Disabled  okay   okayPlease _9305b2</name>
   <tag></tag>
   <elementGuidId>0c17a438-9974-47bb-9a79-5dd44d97ebf6</elementGuidId>
   <selectorCollection>
      <entry>
         <key>XPATH</key>
         <value>//body</value>
      </entry>
      <entry>
         <key>CSS</key>
         <value>body</value>
      </entry>
   </selectorCollection>
   <selectorMethod>XPATH</selectorMethod>
   <smartLocatorCollection>
      <entry>
         <key>SMART_LOCATOR</key>
         <value>body</value>
      </entry>
   </smartLocatorCollection>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>true</useRalativeImagePath>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>tag</name>
      <type>Main</type>
      <value>body</value>
      <webElementGuid>3c33d1e9-e0c2-4957-ad8c-02495557416d</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>text</name>
      <type>Main</type>
      <value>
Auto Bank Disabled  okay   okayPlease stand by  Disable/Enable Settings Log out  home Home search Search add_box Register assessment Reports APP CONFIGURATION campaignBroadcast Messagekeyboard_arrow_down  Personal User   Business User receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid arrow_drop_downPrepaid Roaming  Data Roaming  Dutch Kingdom  International arrow_drop_downPostpaid Roaming  Data Roaming  Dutch Kingdom  International local_gas_stationFuelkeyboard_arrow_down  Sites  Links payment Events Fee add_task Business Supervisor Add menu  brijeshadmin diksha keyboard_arrow_down Locations>29750>Bank DETAILSBANKCONTACTDELIVERYEMPLOYEESHOLIDAYSMARKET PLACETIMEVoice Call Notification   ACCOUNT DETAILS   RESET Bank Name: Aruba Bank  Bank Account Number: 2512000190  Enable Auto Bank-Out Amount  TIME SLOTS - AUTO BANK OUT  check_box_outline_blank 12:00 AMcheck_box_outline_blank 01:00 AMcheck_box_outline_blank 02:00 AMcheck_box_outline_blank 03:00 AMcheck_box_outline_blank 04:00 AMcheck_box_outline_blank 05:00 AMcheck_box_outline_blank 06:00 AMcheck_box_outline_blank 07:00 AMcheck_box_outline_blank 08:00 AMcheck_box_outline_blank 09:00 AMcheck_box_outline_blank 10:00 AMcheck_box_outline_blank 11:00 AMcheck_box_outline_blank 12:00 PMcheck_box_outline_blank 01:00 PMcheck_box_outline_blank 02:00 PMcheck_box 03:00 PMcheck_box_outline_blank 04:00 PMcheck_box_outline_blank 05:00 PMcheck_box_outline_blank 06:00 PMcheck_box_outline_blank 07:00 PMcheck_box_outline_blank 08:00 PMcheck_box_outline_blank 09:00 PMcheck_box_outline_blank 10:00 PMcheck_box_outline_blank 11:00 PM  SAVE   

    
        var refTokUrl = &quot;\/refreshToken&quot;;
        var contSessUrl = &quot;\/continueSession&quot;;
    
    
    
    
    
    
    
    
    
    
    
    



    /*&lt;![CDATA[*/
    window.getTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/config\/autoBankSlots\/getAll&quot;;
    window.getOutletTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/autoBank\/getAll\/&quot;;
    window.postOutletTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/autoBank\/addAll&quot;;
    window.getBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/&quot;;
    window.addBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/add\/&quot;;
    window.resetBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/reset\/&quot;;
    // Threshold Amount
    window.PutThresholdToggle = &quot;https:\/\/stg-vendor.pay.aw\/titan-admin-services\/merchant\/config\/bank\/autoBankOutEnableDisable&quot;;
    window.GetThresholdToggle = &quot;https:\/\/stg-vendor.pay.aw\/titan-admin-services\/merchant\/config\/bank\/autoBankOutEnableDisable&quot;;
    /*]]&gt;*/


    /*&lt;![CDATA[*/
    var contextPath = &quot;&quot;;
    var queryString = [&quot;29750&quot;];
    var mercid  = [&quot;29750&quot;];
    
    // Breadcrumbs
    var breadcrumbsOutlets = &quot;Locations&quot;;
    var breadcrumbsBank = &quot;Bank&quot;;
    
    // Labels and Buttons
    var bankAccountDetailsTitle = &quot;ACCOUNT DETAILS&quot;;
    var updateButton = &quot;UPDATE&quot;;
    var resetButton = &quot;RESET&quot;;
    var bankNameLabel = &quot;Bank Name&quot;;
    var bankAccountNumberLabel = &quot;Bank Account Number&quot;;
    var autoBankoutAmountLabel = &quot;Enable Auto Bank-Out Amount&quot;;
    var switchWebHooksTooltip = &quot;Disable\/Enable&quot;;
    var timeSlotTitle = &quot;TIME SLOTS - AUTO BANK OUT&quot;;
    var saveButton = &quot;SAVE&quot;;
    
    // Tab labels
    var details = &quot;DETAILS&quot;;
    var bank = &quot;BANK&quot;;
    var catalogue = &quot;MARKET PLACE&quot;;
    var contact = &quot;CONTACT&quot;;
    var delivery = &quot;DELIVERY&quot;;
    var employee = &quot;EMPLOYEES&quot;;
    var holiday = &quot;HOLIDAYS&quot;;
    var timings = &quot;TIME&quot;;
    var charges = &quot;CHARGES&quot;;
    var partner = &quot;??tabs.partner_en??&quot;;
    var voiceCallNotification = &quot;Voice Call Notification&quot;;
    
    // Validation messages
    var timings_Update = &quot;Time Slots Updated&quot;;
    var account_number = &quot;Account Number is required&quot;;
    var bank_details_reseted = &quot;Bank details reseted&quot;;
    var bank_details_amount_update = &quot;Amount Updated Successfully&quot;;
    var auto_bank_enabled = &quot;Auto Bank Enabled&quot;;
    var auto_bank_disabled = &quot;Auto Bank Disabled&quot;;
    
    Vue.prototype.$http = axios;
    window.vm_ = new Vue({
        el: '#app',
        data:
            {
                // Context and parameters
                contextPath: contextPath,
                queryString: queryString,
                mercid : mercid ,
                
                // Breadcrumbs
                breadcrumbsOutlets: breadcrumbsOutlets,
                breadcrumbsBank: breadcrumbsBank,
                
                // Labels and Buttons
                bankAccountDetailsTitle: bankAccountDetailsTitle,
                updateButton: updateButton,
                resetButton: resetButton,
                bankNameLabel: bankNameLabel,
                bankAccountNumberLabel: bankAccountNumberLabel,
                autoBankoutAmountLabel: autoBankoutAmountLabel,
                switchWebHooksTooltip: switchWebHooksTooltip,
                timeSlotTitle: timeSlotTitle,
                saveButton: saveButton,
                
                // Navigation
                nav_par_active: 'npv_search_vendor',
                nav_child_active: '',
                
                // Form state
                drawer: true,
                loading_dialog: false,
                
                // Data
                bankTimings: [],
                slectdTimings: [],
                numberRules: [v => !!v || account_number],
                rules: {
                    AmountRequired: (v) => !!v || 'Amount is required',
                    AmountRule: v => !isNaN(parseFloat(v)) &amp;&amp; v >= 0 &amp;&amp; v != -0 || 'Enter Valid Amount',
                },
                activeTab: contextPath + '/search/vendor/outlets/bank?queryString=' + queryString,
                items: [
                    { text: details, link: contextPath + '/search/vendor/outlets/details?queryString=' + queryString },
                    { text: bank, link: contextPath + '/search/vendor/outlets/bank?queryString=' + queryString },
                    { text: contact, link: contextPath + '/search/vendor/outlets/contact?queryString=' + queryString },
                    { text: delivery, link: contextPath + '/search/vendor/outlets/delivery?queryString=' + queryString },
                    { text: employee, link: contextPath + '/search/vendor/outlets/employees?queryString=' + queryString },
                    { text: holiday, link: contextPath + '/search/vendor/outlets/holiday?queryString=' + queryString },
                    { text: catalogue, link: contextPath + '/search/vendor/outlets/catalogue?queryString=' + queryString },
                    { text: timings, link: contextPath + '/search/vendor/outlets/timings?queryString=' + queryString },
                    { text: voiceCallNotification, link: contextPath + '/search/vendor/voice/call/notification?queryString=' + queryString }
                ],
                Timedialog: false,
                dialog: false,
                selected_checkboxes: [],
                bankDetails: [],
                update_button: false,
                reset_button: false,
                value: false,
                toggleThresholdStatus: '',
                toggleThreshold: '',
                
    drawer: true,
    loading_dialog: false,
    debug: true,/* Common for all jsps */
    contain: true,/* Common for all jsps */
    valid_form: false,/* Common for all jsps */
    loading_dialog: false,/*Common for all jsps */
    error_dialog: false,/* Common for all jsps */
    success_dialog: false,
    error_message: &quot;&quot;,
    Confirm_dialog: false,/* Common for all jsps */
    success_message: &quot;&quot;,
    k1: '689A65954BCB43A0BA0D3F2DFABA8301'.replace(/&quot;/g, ''),
    k2: '1772525908034dbc'.replace(/&quot;/g, ''),
    k3: '03565F8F70524672945D9F5A3BCA20CF'.replace(/&quot;/g, ''),
     config_headers: { 
           headers: { 
               'Authorization': 'Bearer ' + 'eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjUyOTUwOSwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJHRS1mV1B0QTdyX2hJUmp0d3hhdlB2OENBN2siLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.dLpv11faPvTAALoBXRpvrVVCw2EvZAKkYFaX6kOZyPxKBTgALqnLId09LLI8PcDp1uftlzemJwwlW6XljZEgFykzSnskW6mvy9kyhsO_A_pEgZO5_g4SmMcv9E3UNy5JjUbGzbl7T_Fq_z7nrk6sr0tggPSpOhDbUZf66A-BF_NxQ4LeGqEdrbzmJ8JowViWVZgsWovvl86wTMeadE-sEBJal8BHf9fJrWOr3np2A9JRVXzllYeeLl5QytQdPmx3Fqm4DRmjoLU9VpND1MNtaC-Tq0ni85vtakjfkEtljxg2khH_GHDzoLaC3nq_R_QW8zXXvAAHCUY7IoL26ce-xQ'.replace(/&quot;/g, ''),
           } 
       },
    search: &quot;&quot;,
    rt_time: null,
    rt_proc: false,
    time: 61,
    sheet: false,
    imageName: '',
imageUrl: '',
imageFile: null,
imageResolutionWidth: 150,
imageResolutionHeight: 150,
selectedImageResolutionWidth : 0,
selectedImageResolutionHeight : 0,
valid_image: true,

                config_headers1: {
                    'Authorization': 'Bearer ' + '&quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjUyOTUwOSwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJHRS1mV1B0QTdyX2hJUmp0d3hhdlB2OENBN2siLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.dLpv11faPvTAALoBXRpvrVVCw2EvZAKkYFaX6kOZyPxKBTgALqnLId09LLI8PcDp1uftlzemJwwlW6XljZEgFykzSnskW6mvy9kyhsO_A_pEgZO5_g4SmMcv9E3UNy5JjUbGzbl7T_Fq_z7nrk6sr0tggPSpOhDbUZf66A-BF_NxQ4LeGqEdrbzmJ8JowViWVZgsWovvl86wTMeadE-sEBJal8BHf9fJrWOr3np2A9JRVXzllYeeLl5QytQdPmx3Fqm4DRmjoLU9VpND1MNtaC-Tq0ni85vtakjfkEtljxg2khH_GHDzoLaC3nq_R_QW8zXXvAAHCUY7IoL26ce-xQ&quot;'.replace(/&quot;/g, ''),
                },
            },
        mounted: function () {
            var vm = this;
            vm.$nextTick(function () {
                document.getElementsByTagName(&quot;BODY&quot;)[0].style.display = &quot;block&quot;;
                vm.loading_dialog = true;
            });
            vm.getBanks();
        },
    });
    /*]]&gt;*/


id(&quot;pay-aw&quot;)/div[@class=&quot;v-dialog__content v-dialog__content--active&quot;]/div[@class=&quot;v-dialog v-dialog--active v-dialog--persistent&quot;]/div[@class=&quot;v-card v-sheet theme--dark success&quot;]/div[@class=&quot;v-card__actions&quot;]/button[@class=&quot;v-btn theme--light white&quot;]/div[@class=&quot;v-btn__content&quot;]</value>
      <webElementGuid>07bbd9fd-0536-4014-a190-fb3bd49dc148</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath</name>
      <type>Main</type>
      <value>/html[1]/body[1]</value>
      <webElementGuid>61be93dc-6494-49c9-a51d-7470d4bc3de8</webElementGuid>
   </webElementProperties>
   <webElementXpaths>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:position</name>
      <type>Main</type>
      <value>//body</value>
      <webElementGuid>76535e29-bff5-4fc1-9db0-06481ef55aa4</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:customAttributes</name>
      <type>Main</type>
      <value>//body[(text() = concat(&quot;
Auto Bank Disabled  okay   okayPlease stand by  Disable/Enable Settings Log out  home Home search Search add_box Register assessment Reports APP CONFIGURATION campaignBroadcast Messagekeyboard_arrow_down  Personal User   Business User receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid arrow_drop_downPrepaid Roaming  Data Roaming  Dutch Kingdom  International arrow_drop_downPostpaid Roaming  Data Roaming  Dutch Kingdom  International local_gas_stationFuelkeyboard_arrow_down  Sites  Links payment Events Fee add_task Business Supervisor Add menu  brijeshadmin diksha keyboard_arrow_down Locations>29750>Bank DETAILSBANKCONTACTDELIVERYEMPLOYEESHOLIDAYSMARKET PLACETIMEVoice Call Notification   ACCOUNT DETAILS   RESET Bank Name: Aruba Bank  Bank Account Number: 2512000190  Enable Auto Bank-Out Amount  TIME SLOTS - AUTO BANK OUT  check_box_outline_blank 12:00 AMcheck_box_outline_blank 01:00 AMcheck_box_outline_blank 02:00 AMcheck_box_outline_blank 03:00 AMcheck_box_outline_blank 04:00 AMcheck_box_outline_blank 05:00 AMcheck_box_outline_blank 06:00 AMcheck_box_outline_blank 07:00 AMcheck_box_outline_blank 08:00 AMcheck_box_outline_blank 09:00 AMcheck_box_outline_blank 10:00 AMcheck_box_outline_blank 11:00 AMcheck_box_outline_blank 12:00 PMcheck_box_outline_blank 01:00 PMcheck_box_outline_blank 02:00 PMcheck_box 03:00 PMcheck_box_outline_blank 04:00 PMcheck_box_outline_blank 05:00 PMcheck_box_outline_blank 06:00 PMcheck_box_outline_blank 07:00 PMcheck_box_outline_blank 08:00 PMcheck_box_outline_blank 09:00 PMcheck_box_outline_blank 10:00 PMcheck_box_outline_blank 11:00 PM  SAVE   

    
        var refTokUrl = &quot;\/refreshToken&quot;;
        var contSessUrl = &quot;\/continueSession&quot;;
    
    
    
    
    
    
    
    
    
    
    
    



    /*&lt;![CDATA[*/
    window.getTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/config\/autoBankSlots\/getAll&quot;;
    window.getOutletTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/autoBank\/getAll\/&quot;;
    window.postOutletTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/autoBank\/addAll&quot;;
    window.getBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/&quot;;
    window.addBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/add\/&quot;;
    window.resetBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/reset\/&quot;;
    // Threshold Amount
    window.PutThresholdToggle = &quot;https:\/\/stg-vendor.pay.aw\/titan-admin-services\/merchant\/config\/bank\/autoBankOutEnableDisable&quot;;
    window.GetThresholdToggle = &quot;https:\/\/stg-vendor.pay.aw\/titan-admin-services\/merchant\/config\/bank\/autoBankOutEnableDisable&quot;;
    /*]]&gt;*/


    /*&lt;![CDATA[*/
    var contextPath = &quot;&quot;;
    var queryString = [&quot;29750&quot;];
    var mercid  = [&quot;29750&quot;];
    
    // Breadcrumbs
    var breadcrumbsOutlets = &quot;Locations&quot;;
    var breadcrumbsBank = &quot;Bank&quot;;
    
    // Labels and Buttons
    var bankAccountDetailsTitle = &quot;ACCOUNT DETAILS&quot;;
    var updateButton = &quot;UPDATE&quot;;
    var resetButton = &quot;RESET&quot;;
    var bankNameLabel = &quot;Bank Name&quot;;
    var bankAccountNumberLabel = &quot;Bank Account Number&quot;;
    var autoBankoutAmountLabel = &quot;Enable Auto Bank-Out Amount&quot;;
    var switchWebHooksTooltip = &quot;Disable\/Enable&quot;;
    var timeSlotTitle = &quot;TIME SLOTS - AUTO BANK OUT&quot;;
    var saveButton = &quot;SAVE&quot;;
    
    // Tab labels
    var details = &quot;DETAILS&quot;;
    var bank = &quot;BANK&quot;;
    var catalogue = &quot;MARKET PLACE&quot;;
    var contact = &quot;CONTACT&quot;;
    var delivery = &quot;DELIVERY&quot;;
    var employee = &quot;EMPLOYEES&quot;;
    var holiday = &quot;HOLIDAYS&quot;;
    var timings = &quot;TIME&quot;;
    var charges = &quot;CHARGES&quot;;
    var partner = &quot;??tabs.partner_en??&quot;;
    var voiceCallNotification = &quot;Voice Call Notification&quot;;
    
    // Validation messages
    var timings_Update = &quot;Time Slots Updated&quot;;
    var account_number = &quot;Account Number is required&quot;;
    var bank_details_reseted = &quot;Bank details reseted&quot;;
    var bank_details_amount_update = &quot;Amount Updated Successfully&quot;;
    var auto_bank_enabled = &quot;Auto Bank Enabled&quot;;
    var auto_bank_disabled = &quot;Auto Bank Disabled&quot;;
    
    Vue.prototype.$http = axios;
    window.vm_ = new Vue({
        el: &quot; , &quot;'&quot; , &quot;#app&quot; , &quot;'&quot; , &quot;,
        data:
            {
                // Context and parameters
                contextPath: contextPath,
                queryString: queryString,
                mercid : mercid ,
                
                // Breadcrumbs
                breadcrumbsOutlets: breadcrumbsOutlets,
                breadcrumbsBank: breadcrumbsBank,
                
                // Labels and Buttons
                bankAccountDetailsTitle: bankAccountDetailsTitle,
                updateButton: updateButton,
                resetButton: resetButton,
                bankNameLabel: bankNameLabel,
                bankAccountNumberLabel: bankAccountNumberLabel,
                autoBankoutAmountLabel: autoBankoutAmountLabel,
                switchWebHooksTooltip: switchWebHooksTooltip,
                timeSlotTitle: timeSlotTitle,
                saveButton: saveButton,
                
                // Navigation
                nav_par_active: &quot; , &quot;'&quot; , &quot;npv_search_vendor&quot; , &quot;'&quot; , &quot;,
                nav_child_active: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
                
                // Form state
                drawer: true,
                loading_dialog: false,
                
                // Data
                bankTimings: [],
                slectdTimings: [],
                numberRules: [v => !!v || account_number],
                rules: {
                    AmountRequired: (v) => !!v || &quot; , &quot;'&quot; , &quot;Amount is required&quot; , &quot;'&quot; , &quot;,
                    AmountRule: v => !isNaN(parseFloat(v)) &amp;&amp; v >= 0 &amp;&amp; v != -0 || &quot; , &quot;'&quot; , &quot;Enter Valid Amount&quot; , &quot;'&quot; , &quot;,
                },
                activeTab: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot; + queryString,
                items: [
                    { text: details, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/details?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: bank, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: contact, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/contact?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: delivery, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/delivery?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: employee, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/employees?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: holiday, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/holiday?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: catalogue, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/catalogue?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: timings, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/timings?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: voiceCallNotification, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/voice/call/notification?queryString=&quot; , &quot;'&quot; , &quot; + queryString }
                ],
                Timedialog: false,
                dialog: false,
                selected_checkboxes: [],
                bankDetails: [],
                update_button: false,
                reset_button: false,
                value: false,
                toggleThresholdStatus: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
                toggleThreshold: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
                
    drawer: true,
    loading_dialog: false,
    debug: true,/* Common for all jsps */
    contain: true,/* Common for all jsps */
    valid_form: false,/* Common for all jsps */
    loading_dialog: false,/*Common for all jsps */
    error_dialog: false,/* Common for all jsps */
    success_dialog: false,
    error_message: &quot;&quot;,
    Confirm_dialog: false,/* Common for all jsps */
    success_message: &quot;&quot;,
    k1: &quot; , &quot;'&quot; , &quot;689A65954BCB43A0BA0D3F2DFABA8301&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k2: &quot; , &quot;'&quot; , &quot;1772525908034dbc&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k3: &quot; , &quot;'&quot; , &quot;03565F8F70524672945D9F5A3BCA20CF&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
     config_headers: { 
           headers: { 
               &quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot;Bearer &quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjUyOTUwOSwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJHRS1mV1B0QTdyX2hJUmp0d3hhdlB2OENBN2siLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.dLpv11faPvTAALoBXRpvrVVCw2EvZAKkYFaX6kOZyPxKBTgALqnLId09LLI8PcDp1uftlzemJwwlW6XljZEgFykzSnskW6mvy9kyhsO_A_pEgZO5_g4SmMcv9E3UNy5JjUbGzbl7T_Fq_z7nrk6sr0tggPSpOhDbUZf66A-BF_NxQ4LeGqEdrbzmJ8JowViWVZgsWovvl86wTMeadE-sEBJal8BHf9fJrWOr3np2A9JRVXzllYeeLl5QytQdPmx3Fqm4DRmjoLU9VpND1MNtaC-Tq0ni85vtakjfkEtljxg2khH_GHDzoLaC3nq_R_QW8zXXvAAHCUY7IoL26ce-xQ&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
           } 
       },
    search: &quot;&quot;,
    rt_time: null,
    rt_proc: false,
    time: 61,
    sheet: false,
    imageName: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
imageUrl: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
imageFile: null,
imageResolutionWidth: 150,
imageResolutionHeight: 150,
selectedImageResolutionWidth : 0,
selectedImageResolutionHeight : 0,
valid_image: true,

                config_headers1: {
                    &quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot;Bearer &quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;&quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjUyOTUwOSwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJHRS1mV1B0QTdyX2hJUmp0d3hhdlB2OENBN2siLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.dLpv11faPvTAALoBXRpvrVVCw2EvZAKkYFaX6kOZyPxKBTgALqnLId09LLI8PcDp1uftlzemJwwlW6XljZEgFykzSnskW6mvy9kyhsO_A_pEgZO5_g4SmMcv9E3UNy5JjUbGzbl7T_Fq_z7nrk6sr0tggPSpOhDbUZf66A-BF_NxQ4LeGqEdrbzmJ8JowViWVZgsWovvl86wTMeadE-sEBJal8BHf9fJrWOr3np2A9JRVXzllYeeLl5QytQdPmx3Fqm4DRmjoLU9VpND1MNtaC-Tq0ni85vtakjfkEtljxg2khH_GHDzoLaC3nq_R_QW8zXXvAAHCUY7IoL26ce-xQ&quot;&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
                },
            },
        mounted: function () {
            var vm = this;
            vm.$nextTick(function () {
                document.getElementsByTagName(&quot;BODY&quot;)[0].style.display = &quot;block&quot;;
                vm.loading_dialog = true;
            });
            vm.getBanks();
        },
    });
    /*]]&gt;*/


id(&quot;pay-aw&quot;)/div[@class=&quot;v-dialog__content v-dialog__content--active&quot;]/div[@class=&quot;v-dialog v-dialog--active v-dialog--persistent&quot;]/div[@class=&quot;v-card v-sheet theme--dark success&quot;]/div[@class=&quot;v-card__actions&quot;]/button[@class=&quot;v-btn theme--light white&quot;]/div[@class=&quot;v-btn__content&quot;]&quot;) or . = concat(&quot;
Auto Bank Disabled  okay   okayPlease stand by  Disable/Enable Settings Log out  home Home search Search add_box Register assessment Reports APP CONFIGURATION campaignBroadcast Messagekeyboard_arrow_down  Personal User   Business User receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid arrow_drop_downPrepaid Roaming  Data Roaming  Dutch Kingdom  International arrow_drop_downPostpaid Roaming  Data Roaming  Dutch Kingdom  International local_gas_stationFuelkeyboard_arrow_down  Sites  Links payment Events Fee add_task Business Supervisor Add menu  brijeshadmin diksha keyboard_arrow_down Locations>29750>Bank DETAILSBANKCONTACTDELIVERYEMPLOYEESHOLIDAYSMARKET PLACETIMEVoice Call Notification   ACCOUNT DETAILS   RESET Bank Name: Aruba Bank  Bank Account Number: 2512000190  Enable Auto Bank-Out Amount  TIME SLOTS - AUTO BANK OUT  check_box_outline_blank 12:00 AMcheck_box_outline_blank 01:00 AMcheck_box_outline_blank 02:00 AMcheck_box_outline_blank 03:00 AMcheck_box_outline_blank 04:00 AMcheck_box_outline_blank 05:00 AMcheck_box_outline_blank 06:00 AMcheck_box_outline_blank 07:00 AMcheck_box_outline_blank 08:00 AMcheck_box_outline_blank 09:00 AMcheck_box_outline_blank 10:00 AMcheck_box_outline_blank 11:00 AMcheck_box_outline_blank 12:00 PMcheck_box_outline_blank 01:00 PMcheck_box_outline_blank 02:00 PMcheck_box 03:00 PMcheck_box_outline_blank 04:00 PMcheck_box_outline_blank 05:00 PMcheck_box_outline_blank 06:00 PMcheck_box_outline_blank 07:00 PMcheck_box_outline_blank 08:00 PMcheck_box_outline_blank 09:00 PMcheck_box_outline_blank 10:00 PMcheck_box_outline_blank 11:00 PM  SAVE   

    
        var refTokUrl = &quot;\/refreshToken&quot;;
        var contSessUrl = &quot;\/continueSession&quot;;
    
    
    
    
    
    
    
    
    
    
    
    



    /*&lt;![CDATA[*/
    window.getTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/config\/autoBankSlots\/getAll&quot;;
    window.getOutletTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/autoBank\/getAll\/&quot;;
    window.postOutletTimeSlotsUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/autoBank\/addAll&quot;;
    window.getBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/&quot;;
    window.addBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/add\/&quot;;
    window.resetBankDetailUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/merchant\/search\/outlet\/bankDetails\/reset\/&quot;;
    // Threshold Amount
    window.PutThresholdToggle = &quot;https:\/\/stg-vendor.pay.aw\/titan-admin-services\/merchant\/config\/bank\/autoBankOutEnableDisable&quot;;
    window.GetThresholdToggle = &quot;https:\/\/stg-vendor.pay.aw\/titan-admin-services\/merchant\/config\/bank\/autoBankOutEnableDisable&quot;;
    /*]]&gt;*/


    /*&lt;![CDATA[*/
    var contextPath = &quot;&quot;;
    var queryString = [&quot;29750&quot;];
    var mercid  = [&quot;29750&quot;];
    
    // Breadcrumbs
    var breadcrumbsOutlets = &quot;Locations&quot;;
    var breadcrumbsBank = &quot;Bank&quot;;
    
    // Labels and Buttons
    var bankAccountDetailsTitle = &quot;ACCOUNT DETAILS&quot;;
    var updateButton = &quot;UPDATE&quot;;
    var resetButton = &quot;RESET&quot;;
    var bankNameLabel = &quot;Bank Name&quot;;
    var bankAccountNumberLabel = &quot;Bank Account Number&quot;;
    var autoBankoutAmountLabel = &quot;Enable Auto Bank-Out Amount&quot;;
    var switchWebHooksTooltip = &quot;Disable\/Enable&quot;;
    var timeSlotTitle = &quot;TIME SLOTS - AUTO BANK OUT&quot;;
    var saveButton = &quot;SAVE&quot;;
    
    // Tab labels
    var details = &quot;DETAILS&quot;;
    var bank = &quot;BANK&quot;;
    var catalogue = &quot;MARKET PLACE&quot;;
    var contact = &quot;CONTACT&quot;;
    var delivery = &quot;DELIVERY&quot;;
    var employee = &quot;EMPLOYEES&quot;;
    var holiday = &quot;HOLIDAYS&quot;;
    var timings = &quot;TIME&quot;;
    var charges = &quot;CHARGES&quot;;
    var partner = &quot;??tabs.partner_en??&quot;;
    var voiceCallNotification = &quot;Voice Call Notification&quot;;
    
    // Validation messages
    var timings_Update = &quot;Time Slots Updated&quot;;
    var account_number = &quot;Account Number is required&quot;;
    var bank_details_reseted = &quot;Bank details reseted&quot;;
    var bank_details_amount_update = &quot;Amount Updated Successfully&quot;;
    var auto_bank_enabled = &quot;Auto Bank Enabled&quot;;
    var auto_bank_disabled = &quot;Auto Bank Disabled&quot;;
    
    Vue.prototype.$http = axios;
    window.vm_ = new Vue({
        el: &quot; , &quot;'&quot; , &quot;#app&quot; , &quot;'&quot; , &quot;,
        data:
            {
                // Context and parameters
                contextPath: contextPath,
                queryString: queryString,
                mercid : mercid ,
                
                // Breadcrumbs
                breadcrumbsOutlets: breadcrumbsOutlets,
                breadcrumbsBank: breadcrumbsBank,
                
                // Labels and Buttons
                bankAccountDetailsTitle: bankAccountDetailsTitle,
                updateButton: updateButton,
                resetButton: resetButton,
                bankNameLabel: bankNameLabel,
                bankAccountNumberLabel: bankAccountNumberLabel,
                autoBankoutAmountLabel: autoBankoutAmountLabel,
                switchWebHooksTooltip: switchWebHooksTooltip,
                timeSlotTitle: timeSlotTitle,
                saveButton: saveButton,
                
                // Navigation
                nav_par_active: &quot; , &quot;'&quot; , &quot;npv_search_vendor&quot; , &quot;'&quot; , &quot;,
                nav_child_active: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
                
                // Form state
                drawer: true,
                loading_dialog: false,
                
                // Data
                bankTimings: [],
                slectdTimings: [],
                numberRules: [v => !!v || account_number],
                rules: {
                    AmountRequired: (v) => !!v || &quot; , &quot;'&quot; , &quot;Amount is required&quot; , &quot;'&quot; , &quot;,
                    AmountRule: v => !isNaN(parseFloat(v)) &amp;&amp; v >= 0 &amp;&amp; v != -0 || &quot; , &quot;'&quot; , &quot;Enter Valid Amount&quot; , &quot;'&quot; , &quot;,
                },
                activeTab: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot; + queryString,
                items: [
                    { text: details, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/details?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: bank, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: contact, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/contact?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: delivery, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/delivery?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: employee, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/employees?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: holiday, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/holiday?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: catalogue, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/catalogue?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: timings, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets/timings?queryString=&quot; , &quot;'&quot; , &quot; + queryString },
                    { text: voiceCallNotification, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/voice/call/notification?queryString=&quot; , &quot;'&quot; , &quot; + queryString }
                ],
                Timedialog: false,
                dialog: false,
                selected_checkboxes: [],
                bankDetails: [],
                update_button: false,
                reset_button: false,
                value: false,
                toggleThresholdStatus: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
                toggleThreshold: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
                
    drawer: true,
    loading_dialog: false,
    debug: true,/* Common for all jsps */
    contain: true,/* Common for all jsps */
    valid_form: false,/* Common for all jsps */
    loading_dialog: false,/*Common for all jsps */
    error_dialog: false,/* Common for all jsps */
    success_dialog: false,
    error_message: &quot;&quot;,
    Confirm_dialog: false,/* Common for all jsps */
    success_message: &quot;&quot;,
    k1: &quot; , &quot;'&quot; , &quot;689A65954BCB43A0BA0D3F2DFABA8301&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k2: &quot; , &quot;'&quot; , &quot;1772525908034dbc&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k3: &quot; , &quot;'&quot; , &quot;03565F8F70524672945D9F5A3BCA20CF&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
     config_headers: { 
           headers: { 
               &quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot;Bearer &quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjUyOTUwOSwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJHRS1mV1B0QTdyX2hJUmp0d3hhdlB2OENBN2siLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.dLpv11faPvTAALoBXRpvrVVCw2EvZAKkYFaX6kOZyPxKBTgALqnLId09LLI8PcDp1uftlzemJwwlW6XljZEgFykzSnskW6mvy9kyhsO_A_pEgZO5_g4SmMcv9E3UNy5JjUbGzbl7T_Fq_z7nrk6sr0tggPSpOhDbUZf66A-BF_NxQ4LeGqEdrbzmJ8JowViWVZgsWovvl86wTMeadE-sEBJal8BHf9fJrWOr3np2A9JRVXzllYeeLl5QytQdPmx3Fqm4DRmjoLU9VpND1MNtaC-Tq0ni85vtakjfkEtljxg2khH_GHDzoLaC3nq_R_QW8zXXvAAHCUY7IoL26ce-xQ&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
           } 
       },
    search: &quot;&quot;,
    rt_time: null,
    rt_proc: false,
    time: 61,
    sheet: false,
    imageName: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
imageUrl: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
imageFile: null,
imageResolutionWidth: 150,
imageResolutionHeight: 150,
selectedImageResolutionWidth : 0,
selectedImageResolutionHeight : 0,
valid_image: true,

                config_headers1: {
                    &quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot;Bearer &quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;&quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjUyOTUwOSwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJHRS1mV1B0QTdyX2hJUmp0d3hhdlB2OENBN2siLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.dLpv11faPvTAALoBXRpvrVVCw2EvZAKkYFaX6kOZyPxKBTgALqnLId09LLI8PcDp1uftlzemJwwlW6XljZEgFykzSnskW6mvy9kyhsO_A_pEgZO5_g4SmMcv9E3UNy5JjUbGzbl7T_Fq_z7nrk6sr0tggPSpOhDbUZf66A-BF_NxQ4LeGqEdrbzmJ8JowViWVZgsWovvl86wTMeadE-sEBJal8BHf9fJrWOr3np2A9JRVXzllYeeLl5QytQdPmx3Fqm4DRmjoLU9VpND1MNtaC-Tq0ni85vtakjfkEtljxg2khH_GHDzoLaC3nq_R_QW8zXXvAAHCUY7IoL26ce-xQ&quot;&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
                },
            },
        mounted: function () {
            var vm = this;
            vm.$nextTick(function () {
                document.getElementsByTagName(&quot;BODY&quot;)[0].style.display = &quot;block&quot;;
                vm.loading_dialog = true;
            });
            vm.getBanks();
        },
    });
    /*]]&gt;*/


id(&quot;pay-aw&quot;)/div[@class=&quot;v-dialog__content v-dialog__content--active&quot;]/div[@class=&quot;v-dialog v-dialog--active v-dialog--persistent&quot;]/div[@class=&quot;v-card v-sheet theme--dark success&quot;]/div[@class=&quot;v-card__actions&quot;]/button[@class=&quot;v-btn theme--light white&quot;]/div[@class=&quot;v-btn__content&quot;]&quot;))]</value>
      <webElementGuid>e9c93d93-7e37-44c2-9285-8dde32de179f</webElementGuid>
   </webElementXpaths>
</WebElementEntity>
