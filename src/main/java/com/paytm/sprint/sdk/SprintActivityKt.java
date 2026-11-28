package com.paytm.sprint.sdk;

import android.content.Context;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"SPRINT_ACTIVITY_LOG_TAG", "", "invokeHostSprintSdkInitializerIfPresent", "", "context", "Landroid/content/Context;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintActivityKt {
    private static final String SPRINT_ACTIVITY_LOG_TAG = "SprintActivity";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeHostSprintSdkInitializerIfPresent(Context context) {
        Object objM429constructorimpl;
        boolean z10;
        Context applicationContext = context.getApplicationContext();
        String string = StringsKt.trim((CharSequence) SprintActivity.hostSprintSdkInitializerClassName).toString();
        if (string.length() == 0) {
            string = SprintActivity.DEFAULT_SPRINT_SDK_INITIALIZER_CLASS;
        }
        try {
            try {
                Class<?> cls = Class.forName(string);
                boolean z11 = true;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Field declaredField = cls.getDeclaredField("INSTANCE");
                    declaredField.setAccessible(true);
                    objM429constructorimpl = Result.m429constructorimpl(declaredField.get(null));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                try {
                    Method declaredMethod = cls.getDeclaredMethod("init", Context.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(objM429constructorimpl, applicationContext);
                    z10 = true;
                } catch (NoSuchMethodException unused) {
                    z10 = false;
                }
                if (z10) {
                    z11 = z10;
                } else {
                    try {
                        Method declaredMethod2 = cls.getDeclaredMethod("init", null);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(objM429constructorimpl, null);
                    } catch (NoSuchMethodException unused2) {
                        z11 = z10;
                    }
                }
                if (z11) {
                    SprintSDK sprintSDK = SprintSDK.INSTANCE;
                    sprintSDK.isInitialized();
                    sprintSDK.isInitialized();
                }
            } catch (InvocationTargetException e10) {
                e10.getCause();
            }
        } catch (ClassNotFoundException | Exception unused3) {
        }
    }
}
