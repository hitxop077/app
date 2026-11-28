package tf9n8a5;

import Z9.Ic4QO;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Jg4Z0Io9 {
    /* JADX WARN: Code duplicated, block: B:31:0x00df  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4 A[SYNTHETIC] */
    public static String aXYSYCVY(String command, boolean z10) {
        Rule ruleGA0EO;
        Process processExec;
        Intrinsics.checkNotNullParameter(command, "command");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            if (z10) {
                processExec = Runtime.getRuntime().exec(new String[]{"/bin/sh", "-c", command});
                Intrinsics.checkNotNullExpressionValue(processExec, "exec(...)");
            } else {
                processExec = Runtime.getRuntime().exec(command);
                Intrinsics.checkNotNullExpressionValue(processExec, "exec(...)");
            }
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 128);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                Appendable appendableAppend = stringBuffer.append((CharSequence) line);
                Intrinsics.checkNotNullExpressionValue(appendableAppend, "append(...)");
                Appendable appendableAppend2 = appendableAppend.append('\n');
                Intrinsics.checkNotNullExpressionValue(appendableAppend2, "append(...)");
                appendableAppend2.append("\n");
            }
        } catch (IOException e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.getLocalizedMessage();
            logUtil.getClass();
            StackTraceElement[] stackTrace = e10.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                if (StringsKt.contains$default((CharSequence) className, (CharSequence) "com.devadvance.rootcloak2.RootCloak$13", false, 2, (Object) null)) {
                    Ic4QO ic4QO = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO);
                    ic4QO.getClass();
                    ruleGA0EO = Ic4QO.gA0EO(47);
                    if (ruleGA0EO != null) {
                        Z9.Ncz6mJ.xAepMXB(ruleGA0EO, "RootCloak&&LSPHooker&&xposed");
                    }
                } else {
                    String className2 = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                    if (StringsKt.contains((CharSequence) className2, (CharSequence) "RootCloak", true)) {
                        Ic4QO ic4QO2 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO2);
                        ic4QO2.getClass();
                        ruleGA0EO = Ic4QO.gA0EO(47);
                        if (ruleGA0EO != null) {
                            Z9.Ncz6mJ.xAepMXB(ruleGA0EO, "RootCloak&&LSPHooker&&xposed");
                        }
                    } else {
                        String className3 = stackTraceElement.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
                        if (StringsKt.contains((CharSequence) className3, (CharSequence) "de.robv.android.xposed.XposedBridge", true)) {
                            Ic4QO ic4QO3 = N5ObrQe.b21f;
                            Intrinsics.checkNotNull(ic4QO3);
                            ic4QO3.getClass();
                            ruleGA0EO = Ic4QO.gA0EO(47);
                            if (ruleGA0EO != null) {
                                Z9.Ncz6mJ.xAepMXB(ruleGA0EO, "RootCloak&&LSPHooker&&xposed");
                            }
                        } else {
                            String className4 = stackTraceElement.getClassName();
                            Intrinsics.checkNotNullExpressionValue(className4, "getClassName(...)");
                            if (StringsKt.contains((CharSequence) className4, (CharSequence) "xposed", true)) {
                                Ic4QO ic4QO4 = N5ObrQe.b21f;
                                Intrinsics.checkNotNull(ic4QO4);
                                ic4QO4.getClass();
                                ruleGA0EO = Ic4QO.gA0EO(47);
                                if (ruleGA0EO != null) {
                                    Z9.Ncz6mJ.xAepMXB(ruleGA0EO, "RootCloak&&LSPHooker&&xposed");
                                }
                            } else {
                                String className5 = stackTraceElement.getClassName();
                                Intrinsics.checkNotNullExpressionValue(className5, "getClassName(...)");
                                if (StringsKt.contains((CharSequence) className5, (CharSequence) "LSPHooker", true)) {
                                    Ic4QO ic4QO5 = N5ObrQe.b21f;
                                    Intrinsics.checkNotNull(ic4QO5);
                                    ic4QO5.getClass();
                                    ruleGA0EO = Ic4QO.gA0EO(47);
                                    if (ruleGA0EO != null) {
                                        Z9.Ncz6mJ.xAepMXB(ruleGA0EO, "RootCloak&&LSPHooker&&xposed");
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return "";
        } catch (Exception e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e11.getLocalizedMessage();
            logUtil2.getClass();
            return "";
        }
    }

    public static String eszJ2B0a(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Process processExec = Runtime.getRuntime().exec(command);
            Intrinsics.checkNotNullExpressionValue(processExec, "exec(...)");
            if (processExec.waitFor() == 0) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 128);
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                    stringBuffer.append("\n");
                }
            } else {
                LogUtil.INSTANCE.getClass();
            }
        } catch (IOException e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
        } catch (Exception e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e11.toString();
            logUtil2.getClass();
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() <= 0) {
            return "";
        }
        LogUtil.INSTANCE.getClass();
        return string;
    }
}
