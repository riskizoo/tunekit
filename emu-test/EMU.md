# Uji emulator TuneKit (revisi 6)

## ABI emulator
x86_64

## Install TuneKit
Performing Streamed Install
Success
package:/data/app/~~gn2j7o2ceMf13YG1wE5jsg==/dev.tunekit.app-A-s67fCeZJ-_6dzNhB3GJQ==/base.apk

## am start -W + foreground
Starting: Intent { cmp=dev.tunekit.app/.MainActivity }
Status: ok
LaunchState: COLD
Activity: dev.tunekit.app/.MainActivity
TotalTime: 1444
WaitTime: 1453
Complete
    topResumedActivity=ActivityRecord{525307b u0 dev.tunekit.app/.MainActivity} t10}
  ResumedActivity: ActivityRecord{525307b u0 dev.tunekit.app/.MainActivity} t10}

## Crash check
12-22 08:52:22.368  6039  6039 W dev.tunekit.app: Accessing hidden method Landroid/os/ServiceManager;->getService(Ljava/lang/String;)Landroid/os/IBinder; (unsupported, reflection, allowed)
12-22 08:52:22.546  6039  6039 W dev.tunekit.app: Accessing hidden method Landroid/view/View;->computeFitSystemWindows(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z (unsupported, reflection, allowed)
12-22 08:52:22.546  6039  6039 W dev.tunekit.app: Accessing hidden method Landroid/view/ViewGroup;->makeOptionalFitsSystemWindows()V (unsupported, reflection, allowed)
12-22 08:52:22.676  6039  6046 I dev.tunekit.app: Compiler allocated 4160KB to compile void android.widget.TextView.<init>(android.content.Context, android.util.AttributeSet, int, int)
12-22 08:52:22.720   485   757 D CoreBackPreview: Window{2f58d9 u0 dev.tunekit.app/dev.tunekit.app.MainActivity}: Setting back callback OnBackInvokedCallbackInfo{mCallback=android.window.IOnBackInvokedCallback$Stub$Proxy@e0c117f, mPriority=0}
12-22 08:52:23.269   485   506 W ziparchive: Unable to open '/data/app/~~gn2j7o2ceMf13YG1wE5jsg==/dev.tunekit.app-A-s67fCeZJ-_6dzNhB3GJQ==/base.dm': No such file or directory
12-22 08:52:23.276   485   506 I ActivityTaskManager: Displayed dev.tunekit.app/.MainActivity: +1s444ms
12-22 08:52:23.307   485   757 D CoreBackPreview: Window{c029329 u0 Splash Screen dev.tunekit.app EXITING}: Setting back callback null
12-22 08:52:23.307   485   504 W InputManager-JNI: Input channel object 'c029329 Splash Screen dev.tunekit.app (client)' was disposed without first being removed with the input manager!
12-22 08:52:23.309  1502  1502 I GoogleInputMethodService: GoogleInputMethodService.onStartInput():1877 onStartInput(EditorInfo{inputType=0x0(NULL) imeOptions=0x0 privateImeOptions=null actionName=UNSPECIFIED actionLabel=null actionId=0 initialSelStart=-1 initialSelEnd=-1 initialCapsMode=0x0 hintText=null label=null packageName=dev.tunekit.app fieldId=-1 fieldName=null extras=null}, false)
12-22 08:52:26.786  5309  5309 I HibernationPolicy: e.android.partnersetup=Thu Jan 01 00:00:00 UTC 1970, com.android.cameraextensions=Thu Jan 01 00:00:00 UTC 1970, com.google.android.apps.wallpaper.nexus=Thu Jan 01 00:00:00 UTC 1970, com.android.localtransport=Tue Dec 22 08:50:53 UTC 2026, com.google.android.apps.nexuslauncher=Tue Dec 22 08:52:23 UTC 2026, com.google.android.nearby.halfsheet=Thu Jan 01 00:00:00 UTC 1970, com.android.carrierdefaultapp=Thu Jan 01 00:00:00 UTC 1970, com.android.theme.font.notoserifsource=Thu Jan 01 00:00:00 UTC 1970, com.android.proxyhandler=Thu Jan 01 00:00:00 UTC 1970, com.google.android.safetycenter.resources=Thu Jan 01 00:00:00 UTC 1970, com.android.internal.display.cutout.emulation.waterfall=Thu Jan 01 00:00:00 UTC 1970, com.android.intentresolver=Thu Jan 01 00:00:00 UTC 1970, com.google.android.connectivity.resources=Thu Jan 01 00:00:00 UTC 1970, com.android.providers.contacts.auto_generated_rro_product__=Thu Jan 01 00:00:00 UTC 1970, com.google.android.feedback=Thu Jan 01 00:00:00 UTC 1970, com.google.android.printservice.recommendation=Thu Jan 01 00:00:00 UTC 1970, com.android.managedprovisioning=Tue Dec 22 08:50:57 UTC 2026, com.android.soundpicker=Thu Jan 01 00:00:00 UTC 1970, com.google.android.documentsui=Tue Dec 22 08:51:34 UTC 2026, com.android.systemui.emulation.pixel_3a_xl=Thu Jan 01 00:00:00 UTC 1970, com.android.systemui.emulation.pixel_6_pro=Thu Jan 01 00:00:00 UTC 1970, com.android.systemui.emulation.pixel_7_pro=Thu Jan 01 00:00:00 UTC 1970, com.google.mainline.telemetry=Thu Jan 01 00:00:00 UTC 1970, com.google.android.systemui.gxoverlay=Thu Jan 01 00:00:00 UTC 1970, com.android.carrierconfig.auto_generated_rro_product__=Thu Jan 01 00:00:00 UTC 1970, com.android.emulator.multidisplay=Tue Dec 22 08:51:17 UTC 2026, dev.tunekit.app=Tue Dec 22 08:52:22 UTC 2026, com.android.providers.partnerbookmarks=Thu Jan 01 00:00:00 UTC 1970, com.android.wallpaper.livepicker=Thu Jan 01 00:00:00 UTC 1970, com.android.providers.telephony.auto_generated_rro_product__=Thu Jan 01 00:00:00 UTC 1970, com.android.phone.auto_generated_rro_vendor__=Thu Jan 01 00:00:00 UTC 1970, com.google.mainline.adservices=Thu Jan 01 00:00:00 UTC 1970, com.android.imsserviceentitlement=Thu Jan 01 00:00:00 UTC 1970, com.google.android.sdksetup=Tue Dec 22 08:50:50 UTC 2026, com.android.internal.emulation.pixel_2_xl=Thu Jan 01 00:00:00 UTC 1970, com.android.internal.emulation.pixel_3_xl=Thu Jan 01 00:00:00 UTC 1970, com.android.internal.emulation.pixel_4_xl=Thu Jan 01 00:00:00 UTC 1970, com.android.storagemanager=Thu Jan 01 00:00:00 UTC 1970, com.android.bookmarkprovider=Thu Jan 01 00:00:00 UTC 1970, com.google.android.overlay.pixelconfigcommon=Thu Jan 01 00:00:00 UTC 1970, com.android.settings=Tue Dec 22 08:52:05 UTC 2026, com.android.systemui.emulation.pixel_3a=Thu Jan 01 00:00:00 UTC 1970, com.android.systemui.emulation.pixel_4a=Thu Jan 01 00:00:00 UTC 1970, com.android.systemui.emulation.pixel_6a=Thu Jan 01 00:00:00 UTC 1970, com.google.android.settings.intelligence=Tue Dec 22 08:52:14 UTC 2026, com.google.android.uwb.resources=Thu Jan 01 00:00:00 UTC 1970, com.android.cts.ctsshim=Thu Jan 01 00:00:00 UTC 1970, com.google.android.wifi.resources=Thu Jan 01 00:00:00 UTC 1970, com.android.remoteprovisioner=Tue Dec 22 08:52:07 UTC 2026, com.google.android.wifi.dialog=Thu Jan 01 00:00:00 UTC 1970, com.android.vpndialogs=Thu Jan 01 00:00:00 UTC 1970, com.google.android.apps.wallpaper=Tue Dec 22 08:50:51 UTC 2026, com.google.android.odad=Thu Jan 01 00:00:00 UTC 1970, com.android.phone=Tue Dec 22 08:50:43 UTC 2026, com.android.shell=Thu Jan 01 00:00:00 UTC 1970, com.android.wallpaperbackup=Thu Jan 01 00:00:00 UTC 1970, com.android.providers.blockednumber=Thu Jan 01 00:00:00 UTC 1970, com.android.settings.auto_generated_rro_product__=Thu Jan 01 00:00:00 UTC 1970, com.android.providers.userdictionary=Thu Jan 01 00:00:00 UTC 1970, com.android.emergency=Tue Dec 22 08:51:55 UTC 2026, com.android.internal.systemui.navbar.gestural=Thu Jan 01 00:00:00 UTC 1970, com.android.location.fused=Tue Dec 22 08
12-22 08:52:27.994  6039  6196 D ProfileInstaller: Installing profile for dev.tunekit.app
12-22 08:52:31.850  6236  6236 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ca98; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 08:52:31.850  6236  6236 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce59; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:31.850  6236  6236 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d99c; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:35.286   485  1912 W NotificationService: Toast already killed. pkg=dev.tunekit.app token=android.os.BinderProxy@46bc03c
12-22 08:52:41.186  6426  6426 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@caa5; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 08:52:41.186  6426  6426 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce66; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:41.187  6426  6426 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9a9; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:44.192  6039  6046 I dev.tunekit.app: Compiler allocated 4355KB to compile void android.view.ViewRootImpl.performTraversals()
12-22 08:52:45.611  6563  6563 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@caae; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 08:52:45.613  6563  6563 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce6f; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:45.616  6563  6563 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9b2; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:48.982   485  2090 W NotificationService: Toast already killed. pkg=dev.tunekit.app token=android.os.BinderProxy@9cf77e
12-22 08:52:51.926  6648  6648 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@cab5; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 08:52:51.926  6648  6648 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce76; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:51.926  6648  6648 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9b9; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:57.473  6673  6673 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@cac0; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 08:52:57.473  6673  6673 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce81; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 08:52:57.473  6673  6673 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9c4; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false

## Dropbox (crash entries, tail)
	at android.os.Binder.execTransactInternal(Binder.java:1280)
	at android.os.Binder.execTransact(Binder.java:1244)
Caused by: android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
	at android.os.ServiceManager.getServiceOrThrow(ServiceManager.java:166)
	at android.app.SystemServiceRegistry$136.createService(SystemServiceRegistry.java:1809)
	at android.app.SystemServiceRegistry$CachedServiceFetcher.getService(SystemServiceRegistry.java:1908)
	... 14 more

========================================
2026-12-22 08:52:04 system_app_wtf (text, 3398 bytes)
Process: com.android.settings
PID: 1101
UID: 1000
Frozen: false
Flags: 0x38c9be45
Package: com.android.settings v33 (13)
Foreground: No
Process-Runtime: 80054
Subject: SystemServiceRegistry
Build: google/sdk_gphone64_x86_64/emu64x:13/TE1A.240213.009/12342917:userdebug/dev-keys
Dropped-Count: 0

android.util.Log$TerribleFailure: No service published for: ethernet
	at android.util.Log.wtf(Log.java:315)
	at android.util.Log.wtf(Log.java:309)
	at android.app.SystemServiceRegistry.onServiceNotFound(SystemServiceRegistry.java:1983)
	at android.app.SystemServiceRegistry$CachedServiceFetcher.getService(SystemServiceRegistry.java:1912)
	at android.app.SystemServiceRegistry.getSystemService(SystemServiceRegistry.java:1585)
	at android.app.ContextImpl.getSystemService(ContextImpl.java:2120)
	at android.content.ContextWrapper.getSystemService(ContextWrapper.java:900)
	at android.content.Context.getSystemService(Context.java:4168)
	at com.android.settings.network.EthernetTetherPreferenceController.<init>(EthernetTetherPreferenceController.java:46)
	at java.lang.reflect.Constructor.newInstance0(Native Method)
	at java.lang.reflect.Constructor.newInstance(Constructor.java:343)
	at com.android.settings.core.BasePreferenceController.createInstance(BasePreferenceController.java:143)
	at com.android.settings.slices.SliceBuilderUtils.getPreferenceController(SliceBuilderUtils.java:362)
	at com.android.settings.slices.SliceDataConverter.getSliceDataFromXML(SliceDataConverter.java:204)
	at com.android.settings.slices.SliceDataConverter.getSliceDataFromProvider(SliceDataConverter.java:149)
	at com.android.settings.slices.SliceDataConverter.getSliceData(SliceDataConverter.java:119)
	at com.android.settings.slices.SlicesIndexer.getSliceData(SlicesIndexer.java:94)
	at com.android.settings.slices.SlicesIndexer.indexSliceData(SlicesIndexer.java:75)
	at com.android.settings.slices.SlicesFeatureProviderImpl.indexSliceData(SlicesFeatureProviderImpl.java:63)
	at com.android.settings.slices.SlicesDatabaseAccessor.verifyIndexing(SlicesDatabaseAccessor.java:194)
	at com.android.settings.slices.SlicesDatabaseAccessor.getSliceUris(SlicesDatabaseAccessor.java:96)
	at com.android.settings.slices.SettingsSliceProvider.onGetSliceDescendants(SettingsSliceProvider.java:332)
	at androidx.slice.compat.SliceProviderWrapperContainer$SliceProviderWrapper.onGetSliceDescendants(SliceProviderWrapperContainer.java:165)
	at android.app.slice.SliceProvider.handleGetDescendants(SliceProvider.java:425)
	at android.app.slice.SliceProvider.call(SliceProvider.java:406)
	at androidx.slice.compat.SliceProviderWrapperContainer$SliceProviderWrapper.call(SliceProviderWrapperContainer.java:122)
	at android.content.ContentProvider.call(ContentProvider.java:2511)
	at android.content.ContentProvider$Transport.call(ContentProvider.java:525)
	at android.content.ContentProviderNative.onTransact(ContentProviderNative.java:295)
	at android.os.Binder.execTransactInternal(Binder.java:1280)
	at android.os.Binder.execTransact(Binder.java:1244)
Caused by: android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
	at android.os.ServiceManager.getServiceOrThrow(ServiceManager.java:166)
	at android.app.SystemServiceRegistry$136.createService(SystemServiceRegistry.java:1809)
	at android.app.SystemServiceRegistry$CachedServiceFetcher.getService(SystemServiceRegistry.java:1908)
	... 27 more


## Shizuku (server + grant + log)

## Proses shizuku
u0_a175       3390   287 13682984 49684 0                   0 S moe.shizuku.privileged.api

## Teks UI dashboard setelah Segarkan
text="Dashboard"
text="Preset"
text="RAM"
text="Game"
text="Penggunaan RAM (dumpsys meminfo)"
text="Segarkan"
text="Tekan Segarkan."

## Teks dialog preset Seimbang
text="Dashboard"
text="Preset"
text="Game"
text="Preset perintah"
text="Perintah berisiko akan selalu minta konfirmasi dan membawa perintah pemulihan."
text="Hemat Baterai"
text="Seimbang"
text="Performa"
text="Game"

## Teks UI setelah preset
text="Dashboard"
text="Preset"
text="Game"
text="Preset perintah"
text="Perintah berisiko akan selalu minta konfirmasi dan membawa perintah pemulihan."
text="Hemat Baterai"
text="Seimbang"
text="Performa"
text="Game"

## Izin
== izin pada manifest gabungan (dumpsys) ==

jumlah kemunculan INTERNET di manifest dump: 0

## Catatan berjalan (notes)
[08:51:03] install TuneKit: 1 x Success
[08:51:06] install Shizuku: 1 x Success
[08:51:16] APK Shizuku: /data/app/~~GNPDSADrYLMv9ituPmfrOQ==/moe.shizuku.privileged.api-6WEsQqiS5wy4Wroflt3AMA==/base.apk
[08:52:19] pm grant API_V23 selesai
[08:52:29] pidof tunekit: 6039
[08:52:29] foreground:     topResumedActivity=ActivityRecord{525307b u0 dev.tunekit.app/.MainActivity} t10}
  ResumedActivity: ActivityRecord{525307b u0 dev.tunekit.app/.MainActivity} t10}
[08:52:29] pidof tunekit akhir: 6039
[08:52:33] tap_text: '354' di 160,378
[08:52:42] Total meminfo muncul: 0
[08:52:42] tap_text: '38' di 129,47
[08:52:46] tap_text: '209' di 160,233
[08:52:53] dialog preset: 0 tombol OK
[08:52:53] tap_text: teks 'OK' TIDAK ditemukan di emu-test/ui-preset-dialog.xml
