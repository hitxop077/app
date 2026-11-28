package Z9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class TjMcvU {
    public static final Regex eszJ2B0a = new Regex(aOrlEQzSQza.fjwzvMnAY);

    public static ArrayList aXYSYCVY() {
        ArrayList arrayList = new ArrayList();
        try {
            List list = (List) RFQ3AA8.eszJ2B0a.getValue();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File((String) (list.size() > 0 ? list.get(0) : ""))), Charsets.UTF_8), 8192);
            try {
                Iterator<String> it2 = TextStreamsKt.lineSequence(bufferedReader).iterator();
                while (it2.hasNext()) {
                    WLWkA wLWkAEszJ2B0a = eszJ2B0a(it2.next());
                    if (wLWkAEszJ2B0a != null) {
                        arrayList.add(wLWkAEszJ2B0a);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                return arrayList;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th4.toString();
            logUtil.getClass();
            return arrayList;
        }
    }

    public static WLWkA eszJ2B0a(String str) {
        try {
            MatchResult matchResultFind$default = Regex.find$default(eszJ2B0a, StringsKt.trimEnd(str, '\n', '\r'), 0, 2, null);
            if (matchResultFind$default == null) {
                return null;
            }
            List<String> groupValues = matchResultFind$default.getGroupValues();
            String str2 = groupValues.get(1);
            long jEszJ2B0a = V4.VVpVRy.eszJ2B0a(str2, 0, str2.length(), 16);
            String str3 = groupValues.get(2);
            return new WLWkA(jEszJ2B0a, V4.VVpVRy.eszJ2B0a(str3, 0, str3.length(), 16), groupValues.get(3), StringsKt.trim((CharSequence) groupValues.get(4)).toString());
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.toString();
            logUtil.getClass();
            return null;
        }
    }
}
