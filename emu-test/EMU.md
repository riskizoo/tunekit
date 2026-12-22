# Uji emulator TuneKit (revisi 7)

## ABI emulator
x86_64

## Install TuneKit
Performing Streamed Install
Success
package:/data/app/~~7Hemow2d2lIrrNYuk9dZoQ==/dev.tunekit.app-_C1mP5B0tef22UiClJy_-A==/base.apk

## am start -W + foreground
Starting: Intent { cmp=dev.tunekit.app/.MainActivity }
Status: ok
LaunchState: COLD
Activity: dev.tunekit.app/.MainActivity
TotalTime: 943
WaitTime: 946
Complete
    topResumedActivity=ActivityRecord{8d9951c u0 dev.tunekit.app/.MainActivity} t10}
  ResumedActivity: ActivityRecord{8d9951c u0 dev.tunekit.app/.MainActivity} t10}

## Crash check
12-22 09:03:29.876  6781  6781 V GraphicsEnvironment: ANGLE GameManagerService for dev.tunekit.app: false
12-22 09:03:29.885  6781  6781 W dev.tunekit.app: Accessing hidden method Landroid/os/ServiceManager;->getService(Ljava/lang/String;)Landroid/os/IBinder; (unsupported, reflection, allowed)
12-22 09:03:29.946  6781  6781 W dev.tunekit.app: Accessing hidden method Landroid/view/View;->computeFitSystemWindows(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z (unsupported, reflection, allowed)
12-22 09:03:29.947  6781  6781 W dev.tunekit.app: Accessing hidden method Landroid/view/ViewGroup;->makeOptionalFitsSystemWindows()V (unsupported, reflection, allowed)
12-22 09:03:30.002  6781  6789 I dev.tunekit.app: Compiler allocated 4160KB to compile void android.widget.TextView.<init>(android.content.Context, android.util.AttributeSet, int, int)
12-22 09:03:30.033   485  2738 D CoreBackPreview: Window{6b9ae67 u0 dev.tunekit.app/dev.tunekit.app.MainActivity}: Setting back callback OnBackInvokedCallbackInfo{mCallback=android.window.IOnBackInvokedCallback$Stub$Proxy@41c94bd, mPriority=0}
12-22 09:03:30.580   485   504 W ziparchive: Unable to open '/data/app/~~7Hemow2d2lIrrNYuk9dZoQ==/dev.tunekit.app-_C1mP5B0tef22UiClJy_-A==/base.dm': No such file or directory
12-22 09:03:30.583   485   504 I ActivityTaskManager: Displayed dev.tunekit.app/.MainActivity: +943ms
12-22 09:03:30.612   485   684 W InputManager-JNI: Input channel object 'bdb8f20 Splash Screen dev.tunekit.app (client)' was disposed without first being removed with the input manager!
12-22 09:03:30.613   485  2549 D CoreBackPreview: Window{bdb8f20 u0 Splash Screen dev.tunekit.app EXITING}: Setting back callback null
12-22 09:03:30.714  1468  1468 I GoogleInputMethodService: GoogleInputMethodService.onStartInput():1877 onStartInput(EditorInfo{inputType=0x0(NULL) imeOptions=0x0 privateImeOptions=null actionName=UNSPECIFIED actionLabel=null actionId=0 initialSelStart=-1 initialSelEnd=-1 initialCapsMode=0x0 hintText=null label=null packageName=dev.tunekit.app fieldId=-1 fieldName=null extras=null}, false)
12-22 09:03:35.138  6781  6898 D ProfileInstaller: Installing profile for dev.tunekit.app
12-22 09:03:38.146  6917  6917 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ca97; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 09:03:38.146  6917  6917 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce58; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:38.146  6917  6917 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d99b; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:41.386   485  1354 W NotificationService: Toast already killed. pkg=dev.tunekit.app token=android.os.BinderProxy@837a1ee
12-22 09:03:48.216  6951  6951 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@caa2; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 09:03:48.216  6951  6951 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce63; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:48.216  6951  6951 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9a6; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:52.220  6985  6985 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@caab; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 09:03:52.221  6985  6985 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce6c; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:52.221  6985  6985 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9af; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:53.146  6781  6789 I dev.tunekit.app: Compiler allocated 4355KB to compile void android.view.ViewRootImpl.performTraversals()
12-22 09:03:55.420   485  2738 W NotificationService: Toast already killed. pkg=dev.tunekit.app token=android.os.BinderProxy@2531510
12-22 09:03:59.279  7019  7019 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@cab6; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 09:03:59.279  7019  7019 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce77; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:03:59.280  7019  7019 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9ba; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:04:04.318  7042  7042 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@cabe; boundsInParent: Rect(0, 0 - 45, 19); boundsInScreen: Rect(323, 38 - 320, 57); packageName: dev.tunekit.app; className: android.widget.TextView; text: Sistem; error: null; maxTextLength: -1; stateDescription: null; contentDescription: null; tooltipText: null; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: false; focused: false; selected: false; clickable: false; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null]; isTextSelectable: false
12-22 09:04:04.318  7042  7042 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@ce7f; boundsInParent: Rect(0, 0 - 72, 48); boundsInScreen: Rect(382, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Ekstra; tooltipText: Ekstra; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false
12-22 09:04:04.318  7042  7042 I AccessibilityNodeInfoDumper: Skipping invisible child: android.view.accessibility.AccessibilityNodeInfo@d9c2; boundsInParent: Rect(0, 0 - 79, 48); boundsInScreen: Rect(454, 24 - 320, 72); packageName: dev.tunekit.app; className: android.widget.LinearLayout; text: null; error: null; maxTextLength: -1; stateDescription: null; contentDescription: Tentang; tooltipText: Tentang; viewIdResName: null; uniqueId: null; checkable: false; checked: false; focusable: true; focused: false; selected: false; clickable: true; longClickable: false; contextClickable: false; enabled: true; password: false; scrollable: false; importantForAccessibility: true; visible: false; actions: [AccessibilityAction: ACTION_FOCUS - null, AccessibilityAction: ACTION_SELECT - null, AccessibilityAction: ACTION_CLEAR_SELECTION - null, AccessibilityAction: ACTION_CLICK - null, AccessibilityAction: ACTION_ACCESSIBILITY_FOCUS - null, AccessibilityAction: ACTION_NEXT_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY - null, AccessibilityAction: ACTION_SET_SELECTION - null, AccessibilityAction: ACTION_SHOW_ON_SCREEN - null, AccessibilityAction: ACTION_SHOW_TOOLTIP - null]; isTextSelectable: false

## Dropbox (crash entries, tail)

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

========================================
2026-12-22 09:02:12 system_server_wtf (text, 1394 bytes)
Process: system_server
Subject: SettingsToPropertiesMapper
Build: google/sdk_gphone64_x86_64/emu64x:13/TE1A.240213.009/12342917:userdebug/dev-keys
Dropped-Count: 0

android.util.Log$TerribleFailure: com.yelp.android,0,com.yy.biu,0,com.groupme.android,0,air.tv.douyu.android,0,com.baidu.mbaby,0,com.vlocker.locker,0,com.znxh.hyhuo,0,com.yixia.xiaokaxiu,0 exceeds system property max length.
	at android.util.Log.wtf(Log.java:315)
	at android.util.Slog.wtf(Slog.java:220)
	at com.android.server.am.SettingsToPropertiesMapper.log(SettingsToPropertiesMapper.java:268)
	at com.android.server.am.SettingsToPropertiesMapper.setProperty(SettingsToPropertiesMapper.java:244)
	at com.android.server.am.SettingsToPropertiesMapper.lambda$updatePropertiesFromSettings$0(SettingsToPropertiesMapper.java:163)
	at com.android.server.am.SettingsToPropertiesMapper.$r8$lambda$u4ZAQtUCEQrnijBladIz73BixoE(Unknown Source:0)
	at com.android.server.am.SettingsToPropertiesMapper$$ExternalSyntheticLambda0.onPropertiesChanged(Unknown Source:2)
	at android.provider.DeviceConfig.lambda$handleChange$0(DeviceConfig.java:1204)
	at android.provider.DeviceConfig$$ExternalSyntheticLambda0.run(Unknown Source:4)
	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1137)
	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:637)
	at java.lang.Thread.run(Thread.java:1012)


## SELinux
Enforcing

## Shizuku (server + grant + log)
Killed 
restarting adbd as root
Killed 

## Proses shizuku
u0_a175       3323   285 13836584 60644 do_epoll_wait       0 S moe.shizuku.privileged.api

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
[09:01:38] install TuneKit: 1 x Success
[09:01:40] install Shizuku: 1 x Success
[09:01:50] APK Shizuku: /data/app/~~eGTQJaLKFNVE3ptddvg0tA==/moe.shizuku.privileged.api-EVOQV6hgBm7VuX8Hj7WzWw==/base.apk
[09:02:41] server belum jalan, coba adb root
[09:03:27] pm grant API_V23 selesai
[09:03:36] pidof tunekit: 6781
[09:03:36] foreground:     topResumedActivity=ActivityRecord{8d9951c u0 dev.tunekit.app/.MainActivity} t10}
  ResumedActivity: ActivityRecord{8d9951c u0 dev.tunekit.app/.MainActivity} t10}
[09:03:36] pidof tunekit akhir: 6781
[09:03:39] tap_text: '354' di 160,378
[09:03:49] Total meminfo muncul: 0
[09:03:49] tap_text: '38' di 129,47
[09:03:53] tap_text: '209' di 160,233
[09:04:00] dialog preset: 0 tombol OK
[09:04:00] tap_text: teks 'OK' TIDAK ditemukan di emu-test/ui-preset-dialog.xml
