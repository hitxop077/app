package Z9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.AttestationHelper;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PURLX {
    public static volatile boolean aXYSYCVY;
    public static final PURLX eszJ2B0a = new PURLX();
    public static final p349lb.MY3jR eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public static final AtomicInteger zDWsfFRp = new AtomicInteger(0);

    public static NkLCk aXYSYCVY(Rule rule) {
        if (!zPJpxWz(rule)) {
            return null;
        }
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        AttestationHelper.Companion companion = AttestationHelper.INSTANCE;
        int iCheckChainSerials = nativeInteractor.checkChainSerials((String[]) companion.getChainSerials().toArray(new String[0]));
        if (iCheckChainSerials <= 0) {
            return null;
        }
        return new NkLCk(ivfTYNl(iCheckChainSerials + "-SERIAL", companion.getChainSerials().toString()));
    }

    public static final void dUI84(String bootStatus) {
        zu.AL02fFI aL02fFI = N5ObrQe.hVQe;
        if (aL02fFI == null) {
            aXYSYCVY = false;
            return;
        }
        if (bootStatus == null) {
            bootStatus = "";
        }
        List<String> serialNumbers = AttestationHelper.INSTANCE.getChainSerialsWithIndex();
        Intrinsics.checkNotNullParameter(bootStatus, "bootStatus");
        Intrinsics.checkNotNullParameter(serialNumbers, "serialNumbers");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new zu.Gyx10a(bootStatus, serialNumbers, aL02fFI, null), 2, null);
    }

    public static final FUFQHvXg eLbhX59K(List list, String str) {
        if (list.isEmpty() || str.length() == 0) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (StringsKt.startsWith$default((String) obj, "2.5.4.5=", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default((CharSequence) it2.next(), (CharSequence) str, false, 2, (Object) null)) {
                    return new NkLCk(ivfTYNl("CurrentCert", str));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) obj2, false, 2, (Object) null)) {
                            return new NkLCk(ivfTYNl("StartwithKnowIDCurrent", str));
                        }
                    }
                }
            }
        }
        return TtSjNo.eszJ2B0a;
    }

    public static NkLCk eszJ2B0a() {
        AttestationHelper.Companion companion = AttestationHelper.INSTANCE;
        List<String> bypassCheck = companion.getBypassCheck();
        if (bypassCheck.isEmpty()) {
            bypassCheck = null;
        }
        if (bypassCheck == null) {
            return null;
        }
        return new NkLCk(bypassCheck + "#" + Ncz6mJ.wZvYQ() + "#" + companion.resultBuilder());
    }

    public static String ivfTYNl(String str, String str2) {
        return str + str2 + "#" + Ncz6mJ.wZvYQ() + "#" + AttestationHelper.INSTANCE.resultBuilder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    public static FUFQHvXg oZ7qYn(Rule rule) {
        List listEmptyList;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        if (attestationResponse == null) {
            return new Qx6rZux1("CE-01");
        }
        String currentX509CertIssuer = AttestationHelper.INSTANCE.getCurrentX509CertIssuer();
        String str = N5ObrQe.miZT;
        FUFQHvXg fUFQHvXg = null;
        String str2 = str.length() > 0 ? str : null;
        List listSplit$default = str2 != null ? StringsKt.split$default((CharSequence) str2, new String[]{"|"}, false, 0, 6, (Object) null) : null;
        if (listSplit$default == null) {
            listSplit$default = CollectionsKt.emptyList();
        }
        List<Params> addparmsList = rule.getAddparmsList();
        if (addparmsList != null) {
            listEmptyList = new ArrayList();
            Iterator<T> it2 = addparmsList.iterator();
            while (it2.hasNext()) {
                String addpar1 = ((Params) it2.next()).getAddpar1();
                if (addpar1 != null) {
                    listEmptyList.add(addpar1);
                }
            }
        } else {
            listEmptyList = 0;
        }
        if (listEmptyList == 0) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it3 = CollectionsKt.listOf((Object[]) new Function0[]{new AX5tPR(attestationResponse), IWl30kg.ihueSqAL, new SiyNFU(rule), new O5Z56VT6(listSplit$default, currentX509CertIssuer), new PUGL0nwi(listEmptyList, currentX509CertIssuer)}).iterator();
        while (it3.hasNext()) {
            FUFQHvXg fUFQHvXg2 = (FUFQHvXg) ((Function0) it3.next()).invoke();
            if (fUFQHvXg2 != null) {
                fUFQHvXg = fUFQHvXg2;
                break;
            }
        }
        if (fUFQHvXg == null) {
            return (listSplit$default.isEmpty() && listEmptyList.isEmpty()) ? new Qx6rZux1("CE-03") : TtSjNo.eszJ2B0a;
        }
        return fUFQHvXg;
    }

    public static void osx7Pl0E(Rule rule, FUFQHvXg fUFQHvXg) {
        LogUtil logUtil = LogUtil.INSTANCE;
        rule.getRuleid();
        Reflection.getOrCreateKotlinClass(fUFQHvXg.getClass()).getSimpleName();
        logUtil.getClass();
        if (fUFQHvXg instanceof NkLCk) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.xAepMXB(rule, ((NkLCk) fUFQHvXg).eszJ2B0a);
            return;
        }
        if (fUFQHvXg instanceof TtSjNo) {
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        } else if (fUFQHvXg instanceof Qx6rZux1) {
            String reason = ((Qx6rZux1) fUFQHvXg).eszJ2B0a;
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), reason);
            N5ObrQe n5ObrQe = N5ObrQe.jEgI;
            if (n5ObrQe != null) {
                n5ObrQe.qrcgs(response);
            }
        }
    }

    public static void rjljd6i() {
        String attestationResInfo;
        try {
            boolean z10 = Boolean.parseBoolean(vu.U080F.aXYSYCVY(Boolean.FALSE, "app_protectt_analytics_data_sent").toString());
            AttestationResponse attestationResponseEszJ2B0a = vu.U080F.eszJ2B0a();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            final String attestationResInfo2 = attestationResponse != null ? attestationResponse.getAttestationResInfo() : null;
            String attestationResInfo3 = attestationResponseEszJ2B0a != null ? attestationResponseEszJ2B0a.getAttestationResInfo() : null;
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            boolean z11 = false;
            if ((Intrinsics.areEqual(attestationResInfo3, nativeInteractor.str306()) || (attestationResponseEszJ2B0a != null && (attestationResInfo = attestationResponseEszJ2B0a.getAttestationResInfo()) != null && StringsKt.contains$default((CharSequence) attestationResInfo, (CharSequence) "ProviderException", false, 2, (Object) null))) && Intrinsics.areEqual(attestationResInfo2, nativeInteractor.str305())) {
                z11 = true;
            }
            boolean zIsEmpty = AttestationHelper.INSTANCE.getChainSerialsWithIndex().isEmpty();
            if ((z10 && !z11) || zIsEmpty || aXYSYCVY) {
                return;
            }
            aXYSYCVY = true;
            new Thread(new Runnable() { // from class: Z9.WhHljYR
                @Override // java.lang.Runnable
                public final void run() {
                    PURLX.dUI84(attestationResInfo2);
                }
            }).start();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "CertChainVerifier", e10.toString(), null, 4, null);
        }
    }

    public static boolean zPJpxWz(Rule rule) {
        List<Params> addparmsList = rule.getAddparmsList();
        boolean z10 = false;
        if (addparmsList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = addparmsList.iterator();
            while (it2.hasNext()) {
                String addpar2 = ((Params) it2.next()).getAddpar2();
                if (addpar2 != null) {
                    arrayList.add(addpar2);
                }
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (Intrinsics.areEqual((String) obj, SDKConstants.FALSE)) {
                        z10 = true;
                        break;
                    }
                }
            }
        }
        return !z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009e A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0030, B:36:0x00c2, B:42:0x00ee, B:41:0x00cc, B:47:0x00f9, B:21:0x0046, B:31:0x0098, B:33:0x009e, B:28:0x0073, B:37:0x00c5), top: B:50:0x0024, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        if (r15.aXYSYCVY(r4, r0) == r1) goto L35;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x009e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [ai.protectt.app.security.shouldnotobfuscated.dto.Rule] */
    /* JADX WARN: Type inference failed for: r14v1, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v5, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [ai.protectt.app.security.shouldnotobfuscated.dto.Rule] */
    /* JADX WARN: Type inference failed for: r2v4, types: [ai.protectt.app.security.shouldnotobfuscated.dto.Rule] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ai.protectt.app.security.shouldnotobfuscated.dto.Rule] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zDWsfFRp(p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.PURLX.zDWsfFRp(ai.protectt.app.security.shouldnotobfuscated.dto.Rule, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
