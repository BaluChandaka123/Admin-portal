<?xml version="1.0" encoding="UTF-8"?>
<WebElementEntity>
   <description></description>
   <name>body_Details Updated  okay   okayPlease sta_d542d4</name>
   <tag></tag>
   <elementGuidId>b5096a61-3245-4fc8-bf67-475e86e33993</elementGuidId>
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
      <webElementGuid>88f39de5-55d3-4441-b8bf-a97979941e1e</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>text</name>
      <type>Main</type>
      <value>
Details Updated  okay   okayPlease stand by Bill PaymentsDigital CodesEventsFoodFuelGas CylinderGood DeedsLotteryMoviesParkingRechargeSetar ServicesShopTransport Settings Log out  home Home search Search add_box Register assessment Reports APP CONFIGURATION campaignBroadcast Messagekeyboard_arrow_down  Personal User   Business User receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid arrow_drop_downPrepaid Roaming  Data Roaming  Dutch Kingdom  International arrow_drop_downPostpaid Roaming  Data Roaming  Dutch Kingdom  International local_gas_stationFuelkeyboard_arrow_down  Sites  Links payment Events Fee add_task Business Supervisor Add menu  brijeshadmin diksha keyboard_arrow_down Parent Vendor>Details>Edit Details  DETAILS LOCATIONS LOGO Edit Details  References4 / 60 Business Name21 / 60 Select Vendor TypeBill Paymentsarrow_drop_down Short Description Description   UPDATE   

    
        var refTokUrl = &quot;\/refreshToken&quot;;
        var contSessUrl = &quot;\/continueSession&quot;;
    
    
    
    
    
    
    
    
    
    
    
    



    /*&lt;![CDATA[*/
    window.getUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/search\/ParentVendor\/get\/&quot;;
    window.getVendorUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/merchant\/config\/serviceTypes&quot;;
    window.putUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/search\/ParentVendor\/update&quot;;
    /*]]&gt;*/


    /*&lt;![CDATA[*/
    var contextPath = &quot;&quot;;
    var mercid = [&quot;2975&quot;];
    
    // Breadcrumbs
    var breadcrumbsParentVendor = &quot;Parent Vendor&quot;;
    var breadcrumbsDetails = &quot;Details&quot;;
    var breadcrumbsEditDetails = &quot;Edit Details&quot;;
    
    // Labels and Buttons
    var editDetailsTitle = &quot;Edit Details&quot;;
    var referenceLabel = &quot;References&quot;;
    var businessNameLabel = &quot;Business Name&quot;;
    var vendorTypeLabel = 'Select Vendor Type';
    var shortDescLabel = &quot;Short Description&quot;;
    var descriptionLabel = &quot;Description&quot;;
    var updateButton = &quot;UPDATE&quot;;
    
    // Tab labels
    var details = &quot;DETAILS&quot;;
    var outlets = &quot;LOCATIONS&quot;;
    var images = &quot;LOGO&quot;;
    
    // Validation messages
    var refrences = &quot;Refrence required&quot;;
    var business_name = &quot;business name required&quot;;
    var description = &quot;description required&quot;;
    var details_Update = &quot;Details Updated&quot;;
    var merchant_special_characters = &quot;Only special characters are not allowed&quot;;
    
    Vue.prototype.$http = axios;
    window.vm_ = new Vue({
        el: '#app',
        data:
        {
            // Context and breadcrumbs
            contextPath: contextPath,
            mercid: mercid,
            breadcrumbsParentVendor: breadcrumbsParentVendor,
            breadcrumbsDetails: breadcrumbsDetails,
            breadcrumbsEditDetails: breadcrumbsEditDetails,
            
            // Labels and Buttons
            editDetailsTitle: editDetailsTitle,
            referenceLabel: referenceLabel,
            businessNameLabel: businessNameLabel,
            vendorTypeLabel: vendorTypeLabel,
            shortDescLabel: shortDescLabel,
            descriptionLabel: descriptionLabel,
            updateButton: updateButton,
            
            // Navigation
            drawer: true,
            nav_par_active: 'npv_search_vendor',
            nav_child_active: '',
            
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
    k1: '86066C09F22544668BBE035CCD1149B7'.replace(/&quot;/g, ''),
    k2: '1771929404932d9b'.replace(/&quot;/g, ''),
    k3: 'C323468F228642EDB7782DB3803224B7'.replace(/&quot;/g, ''),
     config_headers: { 
           headers: { 
               'Authorization': 'Bearer ' + 'eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MTkzMzAwNiwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiI5WEJYNEdBaEZreGU5UUtVcVhUaGhfRTE0cE0iLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.hoP_ZwWzMOc0jxWG-f65YT_uv0BTB67eSL2rbwCMIk94waveAyFCPT3Y8IQNz6j8aUeZKxcRpaVfKZ4ljgignJgf7qNH3f7ci20QorQ3sIBjrpfEveMjVfZ_AJsCscmmjlQEYeNpOF3eE-htKtqZrZ1aTwz2UMRJpT8rPG6fSKnrpHEYmF9U_B1ntrOu4r19EiIWO_2Xn2qsbugaIp-H9SXiLjtLB1ukQJmiA60R0gIKqsY4mWVyxEad1FKvevl-nShoTcujbwNKiSOJxXs51zLrc76KWvE8p5cwx1nFX2V2PV5HrNwqZH-8s0iC8wFfJch4bJFNztqE6vdH7nn6yQ'.replace(/&quot;/g, ''),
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

            
            // Form data
            vendor_search: {},
            vendor_Roles: [],
            
            // Tabs
            activeTab: contextPath + '/search/vendor/details?queryString=' + mercid,
            items: [
                { text: details, link: contextPath + '/search/vendor/details?queryString=' + mercid },
                { text: outlets, link: contextPath + '/search/vendor/outlets?queryString=' + mercid },
                { text: images, link: contextPath + '/search/vendor/images?queryString=' + mercid },
            ],
            
            // Data
            details: [],
            details_edit: {},
            
            // Validation rules
            refRules: [
                v => !!v || refrences,
                v => /[a-zA-Z0-9]{1,}/.test(v) || merchant_special_characters,
                v => v.trim().length >= 1 || merchant_special_characters,
            ],
            businessNameRules: [
                v => !!v || business_name,
                v => /[a-zA-Z0-9]{1,}/.test(v) || merchant_special_characters,
                v => v.trim().length >= 1 || merchant_special_characters,
            ],
            descriptionRules: [
                v => !!v || description,
            ],
        },
        mounted: function ()
        {
            var vm = this;
            vm.$nextTick(function () {
                document.getElementsByTagName(&quot;BODY&quot;)[0].style.display = &quot;block&quot;;
                vm.loading_dialog = true;
            });
            vm.getDetails();
        },
    });
    /*]]&gt;*/


id(&quot;pay-aw&quot;)/div[@class=&quot;application--wrap&quot;]/main[@class=&quot;v-content&quot;]/div[@class=&quot;v-content__wrap&quot;]/div[@class=&quot;container fluid&quot;]/div[@class=&quot;v-tabs&quot;]/div[@class=&quot;v-tabs__bar theme--light white&quot;]/div[@class=&quot;v-tabs__wrapper&quot;]/div[@class=&quot;v-tabs__container v-tabs__container--grow&quot;]/div[@class=&quot;v-tabs__div&quot;]/a[@class=&quot;v-tabs__item&quot;]</value>
      <webElementGuid>462a8d48-9ab8-45e5-9223-7ec3a084fa29</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath</name>
      <type>Main</type>
      <value>/html[1]/body[1]</value>
      <webElementGuid>9664e0e3-a2a0-44e6-aa71-35404ab39157</webElementGuid>
   </webElementProperties>
   <webElementXpaths>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:position</name>
      <type>Main</type>
      <value>//body</value>
      <webElementGuid>757c0313-6f07-4583-af98-784c720ef4e0</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:customAttributes</name>
      <type>Main</type>
      <value>//body[(text() = concat(&quot;
Details Updated  okay   okayPlease stand by Bill PaymentsDigital CodesEventsFoodFuelGas CylinderGood DeedsLotteryMoviesParkingRechargeSetar ServicesShopTransport Settings Log out  home Home search Search add_box Register assessment Reports APP CONFIGURATION campaignBroadcast Messagekeyboard_arrow_down  Personal User   Business User receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid arrow_drop_downPrepaid Roaming  Data Roaming  Dutch Kingdom  International arrow_drop_downPostpaid Roaming  Data Roaming  Dutch Kingdom  International local_gas_stationFuelkeyboard_arrow_down  Sites  Links payment Events Fee add_task Business Supervisor Add menu  brijeshadmin diksha keyboard_arrow_down Parent Vendor>Details>Edit Details  DETAILS LOCATIONS LOGO Edit Details  References4 / 60 Business Name21 / 60 Select Vendor TypeBill Paymentsarrow_drop_down Short Description Description   UPDATE   

    
        var refTokUrl = &quot;\/refreshToken&quot;;
        var contSessUrl = &quot;\/continueSession&quot;;
    
    
    
    
    
    
    
    
    
    
    
    



    /*&lt;![CDATA[*/
    window.getUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/search\/ParentVendor\/get\/&quot;;
    window.getVendorUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/merchant\/config\/serviceTypes&quot;;
    window.putUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/search\/ParentVendor\/update&quot;;
    /*]]&gt;*/


    /*&lt;![CDATA[*/
    var contextPath = &quot;&quot;;
    var mercid = [&quot;2975&quot;];
    
    // Breadcrumbs
    var breadcrumbsParentVendor = &quot;Parent Vendor&quot;;
    var breadcrumbsDetails = &quot;Details&quot;;
    var breadcrumbsEditDetails = &quot;Edit Details&quot;;
    
    // Labels and Buttons
    var editDetailsTitle = &quot;Edit Details&quot;;
    var referenceLabel = &quot;References&quot;;
    var businessNameLabel = &quot;Business Name&quot;;
    var vendorTypeLabel = &quot; , &quot;'&quot; , &quot;Select Vendor Type&quot; , &quot;'&quot; , &quot;;
    var shortDescLabel = &quot;Short Description&quot;;
    var descriptionLabel = &quot;Description&quot;;
    var updateButton = &quot;UPDATE&quot;;
    
    // Tab labels
    var details = &quot;DETAILS&quot;;
    var outlets = &quot;LOCATIONS&quot;;
    var images = &quot;LOGO&quot;;
    
    // Validation messages
    var refrences = &quot;Refrence required&quot;;
    var business_name = &quot;business name required&quot;;
    var description = &quot;description required&quot;;
    var details_Update = &quot;Details Updated&quot;;
    var merchant_special_characters = &quot;Only special characters are not allowed&quot;;
    
    Vue.prototype.$http = axios;
    window.vm_ = new Vue({
        el: &quot; , &quot;'&quot; , &quot;#app&quot; , &quot;'&quot; , &quot;,
        data:
        {
            // Context and breadcrumbs
            contextPath: contextPath,
            mercid: mercid,
            breadcrumbsParentVendor: breadcrumbsParentVendor,
            breadcrumbsDetails: breadcrumbsDetails,
            breadcrumbsEditDetails: breadcrumbsEditDetails,
            
            // Labels and Buttons
            editDetailsTitle: editDetailsTitle,
            referenceLabel: referenceLabel,
            businessNameLabel: businessNameLabel,
            vendorTypeLabel: vendorTypeLabel,
            shortDescLabel: shortDescLabel,
            descriptionLabel: descriptionLabel,
            updateButton: updateButton,
            
            // Navigation
            drawer: true,
            nav_par_active: &quot; , &quot;'&quot; , &quot;npv_search_vendor&quot; , &quot;'&quot; , &quot;,
            nav_child_active: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
            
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
    k1: &quot; , &quot;'&quot; , &quot;86066C09F22544668BBE035CCD1149B7&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k2: &quot; , &quot;'&quot; , &quot;1771929404932d9b&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k3: &quot; , &quot;'&quot; , &quot;C323468F228642EDB7782DB3803224B7&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
     config_headers: { 
           headers: { 
               &quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot;Bearer &quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MTkzMzAwNiwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiI5WEJYNEdBaEZreGU5UUtVcVhUaGhfRTE0cE0iLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.hoP_ZwWzMOc0jxWG-f65YT_uv0BTB67eSL2rbwCMIk94waveAyFCPT3Y8IQNz6j8aUeZKxcRpaVfKZ4ljgignJgf7qNH3f7ci20QorQ3sIBjrpfEveMjVfZ_AJsCscmmjlQEYeNpOF3eE-htKtqZrZ1aTwz2UMRJpT8rPG6fSKnrpHEYmF9U_B1ntrOu4r19EiIWO_2Xn2qsbugaIp-H9SXiLjtLB1ukQJmiA60R0gIKqsY4mWVyxEad1FKvevl-nShoTcujbwNKiSOJxXs51zLrc76KWvE8p5cwx1nFX2V2PV5HrNwqZH-8s0iC8wFfJch4bJFNztqE6vdH7nn6yQ&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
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

            
            // Form data
            vendor_search: {},
            vendor_Roles: [],
            
            // Tabs
            activeTab: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/details?queryString=&quot; , &quot;'&quot; , &quot; + mercid,
            items: [
                { text: details, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/details?queryString=&quot; , &quot;'&quot; , &quot; + mercid },
                { text: outlets, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets?queryString=&quot; , &quot;'&quot; , &quot; + mercid },
                { text: images, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/images?queryString=&quot; , &quot;'&quot; , &quot; + mercid },
            ],
            
            // Data
            details: [],
            details_edit: {},
            
            // Validation rules
            refRules: [
                v => !!v || refrences,
                v => /[a-zA-Z0-9]{1,}/.test(v) || merchant_special_characters,
                v => v.trim().length >= 1 || merchant_special_characters,
            ],
            businessNameRules: [
                v => !!v || business_name,
                v => /[a-zA-Z0-9]{1,}/.test(v) || merchant_special_characters,
                v => v.trim().length >= 1 || merchant_special_characters,
            ],
            descriptionRules: [
                v => !!v || description,
            ],
        },
        mounted: function ()
        {
            var vm = this;
            vm.$nextTick(function () {
                document.getElementsByTagName(&quot;BODY&quot;)[0].style.display = &quot;block&quot;;
                vm.loading_dialog = true;
            });
            vm.getDetails();
        },
    });
    /*]]&gt;*/


id(&quot;pay-aw&quot;)/div[@class=&quot;application--wrap&quot;]/main[@class=&quot;v-content&quot;]/div[@class=&quot;v-content__wrap&quot;]/div[@class=&quot;container fluid&quot;]/div[@class=&quot;v-tabs&quot;]/div[@class=&quot;v-tabs__bar theme--light white&quot;]/div[@class=&quot;v-tabs__wrapper&quot;]/div[@class=&quot;v-tabs__container v-tabs__container--grow&quot;]/div[@class=&quot;v-tabs__div&quot;]/a[@class=&quot;v-tabs__item&quot;]&quot;) or . = concat(&quot;
Details Updated  okay   okayPlease stand by Bill PaymentsDigital CodesEventsFoodFuelGas CylinderGood DeedsLotteryMoviesParkingRechargeSetar ServicesShopTransport Settings Log out  home Home search Search add_box Register assessment Reports APP CONFIGURATION campaignBroadcast Messagekeyboard_arrow_down  Personal User   Business User receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid arrow_drop_downPrepaid Roaming  Data Roaming  Dutch Kingdom  International arrow_drop_downPostpaid Roaming  Data Roaming  Dutch Kingdom  International local_gas_stationFuelkeyboard_arrow_down  Sites  Links payment Events Fee add_task Business Supervisor Add menu  brijeshadmin diksha keyboard_arrow_down Parent Vendor>Details>Edit Details  DETAILS LOCATIONS LOGO Edit Details  References4 / 60 Business Name21 / 60 Select Vendor TypeBill Paymentsarrow_drop_down Short Description Description   UPDATE   

    
        var refTokUrl = &quot;\/refreshToken&quot;;
        var contSessUrl = &quot;\/continueSession&quot;;
    
    
    
    
    
    
    
    
    
    
    
    



    /*&lt;![CDATA[*/
    window.getUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/search\/ParentVendor\/get\/&quot;;
    window.getVendorUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/merchant\/config\/serviceTypes&quot;;
    window.putUrl = &quot;https:\/\/stg-admin.pay.aw\/titan-admin-services\/admin\/search\/ParentVendor\/update&quot;;
    /*]]&gt;*/


    /*&lt;![CDATA[*/
    var contextPath = &quot;&quot;;
    var mercid = [&quot;2975&quot;];
    
    // Breadcrumbs
    var breadcrumbsParentVendor = &quot;Parent Vendor&quot;;
    var breadcrumbsDetails = &quot;Details&quot;;
    var breadcrumbsEditDetails = &quot;Edit Details&quot;;
    
    // Labels and Buttons
    var editDetailsTitle = &quot;Edit Details&quot;;
    var referenceLabel = &quot;References&quot;;
    var businessNameLabel = &quot;Business Name&quot;;
    var vendorTypeLabel = &quot; , &quot;'&quot; , &quot;Select Vendor Type&quot; , &quot;'&quot; , &quot;;
    var shortDescLabel = &quot;Short Description&quot;;
    var descriptionLabel = &quot;Description&quot;;
    var updateButton = &quot;UPDATE&quot;;
    
    // Tab labels
    var details = &quot;DETAILS&quot;;
    var outlets = &quot;LOCATIONS&quot;;
    var images = &quot;LOGO&quot;;
    
    // Validation messages
    var refrences = &quot;Refrence required&quot;;
    var business_name = &quot;business name required&quot;;
    var description = &quot;description required&quot;;
    var details_Update = &quot;Details Updated&quot;;
    var merchant_special_characters = &quot;Only special characters are not allowed&quot;;
    
    Vue.prototype.$http = axios;
    window.vm_ = new Vue({
        el: &quot; , &quot;'&quot; , &quot;#app&quot; , &quot;'&quot; , &quot;,
        data:
        {
            // Context and breadcrumbs
            contextPath: contextPath,
            mercid: mercid,
            breadcrumbsParentVendor: breadcrumbsParentVendor,
            breadcrumbsDetails: breadcrumbsDetails,
            breadcrumbsEditDetails: breadcrumbsEditDetails,
            
            // Labels and Buttons
            editDetailsTitle: editDetailsTitle,
            referenceLabel: referenceLabel,
            businessNameLabel: businessNameLabel,
            vendorTypeLabel: vendorTypeLabel,
            shortDescLabel: shortDescLabel,
            descriptionLabel: descriptionLabel,
            updateButton: updateButton,
            
            // Navigation
            drawer: true,
            nav_par_active: &quot; , &quot;'&quot; , &quot;npv_search_vendor&quot; , &quot;'&quot; , &quot;,
            nav_child_active: &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
            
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
    k1: &quot; , &quot;'&quot; , &quot;86066C09F22544668BBE035CCD1149B7&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k2: &quot; , &quot;'&quot; , &quot;1771929404932d9b&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
    k3: &quot; , &quot;'&quot; , &quot;C323468F228642EDB7782DB3803224B7&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
     config_headers: { 
           headers: { 
               &quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot;Bearer &quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MTkzMzAwNiwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiI5WEJYNEdBaEZreGU5UUtVcVhUaGhfRTE0cE0iLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.hoP_ZwWzMOc0jxWG-f65YT_uv0BTB67eSL2rbwCMIk94waveAyFCPT3Y8IQNz6j8aUeZKxcRpaVfKZ4ljgignJgf7qNH3f7ci20QorQ3sIBjrpfEveMjVfZ_AJsCscmmjlQEYeNpOF3eE-htKtqZrZ1aTwz2UMRJpT8rPG6fSKnrpHEYmF9U_B1ntrOu4r19EiIWO_2Xn2qsbugaIp-H9SXiLjtLB1ukQJmiA60R0gIKqsY4mWVyxEad1FKvevl-nShoTcujbwNKiSOJxXs51zLrc76KWvE8p5cwx1nFX2V2PV5HrNwqZH-8s0iC8wFfJch4bJFNztqE6vdH7nn6yQ&quot; , &quot;'&quot; , &quot;.replace(/&quot;/g, &quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;),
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

            
            // Form data
            vendor_search: {},
            vendor_Roles: [],
            
            // Tabs
            activeTab: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/details?queryString=&quot; , &quot;'&quot; , &quot; + mercid,
            items: [
                { text: details, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/details?queryString=&quot; , &quot;'&quot; , &quot; + mercid },
                { text: outlets, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/outlets?queryString=&quot; , &quot;'&quot; , &quot; + mercid },
                { text: images, link: contextPath + &quot; , &quot;'&quot; , &quot;/search/vendor/images?queryString=&quot; , &quot;'&quot; , &quot; + mercid },
            ],
            
            // Data
            details: [],
            details_edit: {},
            
            // Validation rules
            refRules: [
                v => !!v || refrences,
                v => /[a-zA-Z0-9]{1,}/.test(v) || merchant_special_characters,
                v => v.trim().length >= 1 || merchant_special_characters,
            ],
            businessNameRules: [
                v => !!v || business_name,
                v => /[a-zA-Z0-9]{1,}/.test(v) || merchant_special_characters,
                v => v.trim().length >= 1 || merchant_special_characters,
            ],
            descriptionRules: [
                v => !!v || description,
            ],
        },
        mounted: function ()
        {
            var vm = this;
            vm.$nextTick(function () {
                document.getElementsByTagName(&quot;BODY&quot;)[0].style.display = &quot;block&quot;;
                vm.loading_dialog = true;
            });
            vm.getDetails();
        },
    });
    /*]]&gt;*/


id(&quot;pay-aw&quot;)/div[@class=&quot;application--wrap&quot;]/main[@class=&quot;v-content&quot;]/div[@class=&quot;v-content__wrap&quot;]/div[@class=&quot;container fluid&quot;]/div[@class=&quot;v-tabs&quot;]/div[@class=&quot;v-tabs__bar theme--light white&quot;]/div[@class=&quot;v-tabs__wrapper&quot;]/div[@class=&quot;v-tabs__container v-tabs__container--grow&quot;]/div[@class=&quot;v-tabs__div&quot;]/a[@class=&quot;v-tabs__item&quot;]&quot;))]</value>
      <webElementGuid>289bcab6-abf6-48db-a674-bb49d33be91c</webElementGuid>
   </webElementXpaths>
</WebElementEntity>
