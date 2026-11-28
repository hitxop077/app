package Ni;

import Fi.JQAVH;
import Oi.AAnYcst;
import Si.VVpVRy;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.core.RFQ3AA8;
import net.one97.paytm.phoenix.manager.N1vNRFSd;
import net.one97.paytm.phoenix.provider.PhoenixActivityResultProvider;
import net.one97.paytm.phoenix.util.ECK8f;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final C0127MY3jR ivfTYNl = new C0127MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final String aXYSYCVY;
    public N1vNRFSd eLbhX59K;
    public final Oi.MY3jR eszJ2B0a;
    public final Map zDWsfFRp;

    /* JADX INFO: renamed from: Ni.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0127MY3jR {
        public /* synthetic */ C0127MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0127MY3jR() {
        }
    }

    public MY3jR(Oi.MY3jR uiProvider) {
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        this.eszJ2B0a = uiProvider;
        this.aXYSYCVY = "PhoenixActivityRequestResultHandler";
        this.zDWsfFRp = new LinkedHashMap();
    }

    public static /* synthetic */ void qLLw0g(MY3jR mY3jR, String[] strArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 101;
        }
        mY3jR.zPJpxWz(strArr, i10);
    }

    public final boolean aXYSYCVY(int i10) {
        return this.zDWsfFRp.containsKey(Integer.valueOf(i10));
    }

    public final void dUI84(int i10, String[] permissions, int[] grantResults, AAnYcst phoenixObservableHandler) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Intrinsics.checkNotNullParameter(phoenixObservableHandler, "phoenixObservableHandler");
        if (i10 == 101) {
            if (grantResults.length == 0) {
                phoenixObservableHandler.mTWLV().eszJ2B0a(Boolean.FALSE);
            } else {
                phoenixObservableHandler.mTWLV().aXYSYCVY(new Pair(permissions, grantResults));
            }
        }
    }

    public final String eLbhX59K(int i10, String str) {
        String str2 = (String) this.zDWsfFRp.get(Integer.valueOf(i10));
        return str2 == null ? str : str2;
    }

    public final void eszJ2B0a(int i10, String str) {
        this.zDWsfFRp.put(Integer.valueOf(i10), str);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0286  */
    /* JADX WARN: Code duplicated, block: B:116:0x028c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0295  */
    /* JADX WARN: Code duplicated, block: B:121:0x029f  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    public final void ivfTYNl(int i10, int i11, Intent intent, AAnYcst phoenixObservableHandler, String str, boolean z10, List list) {
        int i12;
        int i13;
        Intent intent2;
        Object objOnActivityResult;
        Object obj;
        Uri data;
        Context contextCa3iT;
        ClipData clipData;
        Uri data2;
        net.one97.paytm.phoenix.util.N1vNRFSd n1vNRFSdQLLw0g;
        Object obj2;
        AAnYcst.LNd998w lNd998wDUI84;
        Object obj3;
        Intrinsics.checkNotNullParameter(phoenixObservableHandler, "phoenixObservableHandler");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.aXYSYCVY, "onActivityResult: requestCode and resultcode" + i10 + i11 + intent);
        JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixActivityResultProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixActivityResultProvider phoenixActivityResultProvider = (PhoenixActivityResultProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (str == null) {
            str = "";
        }
        String strELbhX59K = eLbhX59K(i10, str);
        Context contextCa3iT2 = this.eszJ2B0a.ca3iT();
        Object obj4 = 0;
        strELbhX59K = null;
        strELbhX59K = null;
        String strELbhX59K2 = null;
        if (contextCa3iT2 == null || phoenixActivityResultProvider == null) {
            i12 = i10;
            i13 = i11;
            intent2 = intent;
            objOnActivityResult = null;
        } else {
            i12 = i10;
            i13 = i11;
            intent2 = intent;
            objOnActivityResult = phoenixActivityResultProvider.onActivityResult(contextCa3iT2, this.eszJ2B0a, i12, i13, intent2);
        }
        ycaGN.eszJ2B0a(this.aXYSYCVY, "onActivityResult: actionName and result " + strELbhX59K + objOnActivityResult);
        if (i12 == 1) {
            Uri data3 = intent2 != null ? intent2.getData() : null;
            ycaGN.eszJ2B0a(this.aXYSYCVY, "onActivityResult: data1 " + data3);
            if (data3 != null) {
                int i14 = 2;
                new VVpVRy(this.eszJ2B0a, obj4, i14, obj4).ivfTYNl(data3);
                new VVpVRy(this.eszJ2B0a, obj4, i14, obj4).eLbhX59K(data3);
            }
        }
        ycaGN.eszJ2B0a("CA-158302", "PhoenixActivityRequestResultHandler when (actionName)-> " + strELbhX59K);
        switch (strELbhX59K.hashCode()) {
            case -582107739:
                if (strELbhX59K.equals("paytmPayment")) {
                    obj3 = objOnActivityResult;
                    lNd998wDUI84 = phoenixObservableHandler.uYRSwDm();
                }
                obj = obj3;
                n1vNRFSdQLLw0g = lNd998wDUI84;
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case -567028024:
                if (strELbhX59K.equals("paytmLogin")) {
                    ycaGN.eszJ2B0a(this.aXYSYCVY, "Login Result: " + objOnActivityResult);
                    obj3 = objOnActivityResult;
                    lNd998wDUI84 = phoenixObservableHandler.eLbhX59K();
                }
                obj = obj3;
                n1vNRFSdQLLw0g = lNd998wDUI84;
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case -450254537:
                if (strELbhX59K.equals("phoenixHtmlPickFile")) {
                    N1vNRFSd n1vNRFSd = this.eLbhX59K;
                    Object objZPJpxWz = n1vNRFSd != null ? n1vNRFSd.zPJpxWz(i13, intent2, z10, list) : null;
                    N1vNRFSd n1vNRFSd2 = this.eLbhX59K;
                    if (Intrinsics.areEqual(objZPJpxWz, n1vNRFSd2 != null ? n1vNRFSd2.osx7Pl0E() : 0)) {
                        return;
                    }
                    n1vNRFSdQLLw0g = phoenixObservableHandler.qLLw0g();
                    obj = objZPJpxWz;
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case -102536757:
                if (strELbhX59K.equals("paytmAuthenticateOnDevice")) {
                    obj = null;
                    n1vNRFSdQLLw0g = phoenixObservableHandler.dUI84();
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 149583061:
                if (strELbhX59K.equals("paytmFetchComsContact")) {
                    if (i12 != 1232) {
                        return;
                    }
                    obj3 = objOnActivityResult;
                    lNd998wDUI84 = phoenixObservableHandler.dUI84();
                }
                obj = obj3;
                n1vNRFSdQLLw0g = lNd998wDUI84;
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 554800697:
                if (strELbhX59K.equals("paytmInvokeAuthSDK")) {
                    Integer numValueOf = Integer.valueOf(i13);
                    n1vNRFSdQLLw0g = phoenixObservableHandler.eszJ2B0a();
                    obj = numValueOf;
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 600163783:
                if (strELbhX59K.equals("paytmOpenGallery")) {
                    if (intent2 != null && (data = intent2.getData()) != null && (contextCa3iT = this.eszJ2B0a.ca3iT()) != null) {
                        strELbhX59K2 = ECK8f.eszJ2B0a.eLbhX59K(contextCa3iT, data);
                    }
                    obj = strELbhX59K2;
                    n1vNRFSdQLLw0g = phoenixObservableHandler.qLLw0g();
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 677282122:
                if (strELbhX59K.equals("paytmGetLocation")) {
                    if (i12 != 101) {
                        return;
                    }
                    obj3 = objOnActivityResult;
                    lNd998wDUI84 = phoenixObservableHandler.rjljd6i();
                }
                obj = obj3;
                n1vNRFSdQLLw0g = lNd998wDUI84;
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 700206469:
                if (strELbhX59K.equals("paytmCaptureImageFromCamera")) {
                    Boolean bool = Boolean.TRUE;
                    n1vNRFSdQLLw0g = phoenixObservableHandler.qLLw0g();
                    obj = bool;
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 980256929:
                if (strELbhX59K.equals("paytmAuthHandler")) {
                    Object obj5 = i12 == 56 ? intent2 : objOnActivityResult;
                    ycaGN.eszJ2B0a(this.aXYSYCVY, "AUTH_HANDLER Result: " + objOnActivityResult);
                    n1vNRFSdQLLw0g = phoenixObservableHandler.eLbhX59K();
                    obj = obj5;
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 1071025169:
                if (strELbhX59K.equals("textScanner")) {
                    ycaGN.eszJ2B0a(this.aXYSYCVY, "TEXT_SCANNER Result: " + objOnActivityResult);
                    obj = intent2;
                    n1vNRFSdQLLw0g = phoenixObservableHandler.jAM6dcNA();
                }
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 1306974590:
                if (strELbhX59K.equals("paytmPickFile")) {
                    ArrayList arrayList = new ArrayList(10);
                    if ((intent2 != null ? intent2.getClipData() : null) == null) {
                        if (intent2 != null && (data2 = intent2.getData()) != null) {
                            arrayList.add(data2);
                        }
                    } else if (intent2 != null && (clipData = intent2.getClipData()) != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i15 = 0; i15 < itemCount; i15++) {
                            arrayList.add(clipData.getItemAt(i15).getUri());
                        }
                    }
                    obj3 = arrayList;
                    lNd998wDUI84 = phoenixObservableHandler.qLLw0g();
                }
                obj = obj3;
                n1vNRFSdQLLw0g = lNd998wDUI84;
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
            case 1756156877:
                if (strELbhX59K.equals("paytmNavigateTo")) {
                    obj3 = objOnActivityResult;
                    lNd998wDUI84 = phoenixObservableHandler.dUI84();
                }
                obj = obj3;
                n1vNRFSdQLLw0g = lNd998wDUI84;
                obj2 = obj;
                if (i13 != -1) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                        obj2 = obj;
                        if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                            obj2 = obj;
                            if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                                obj2 = Boolean.FALSE;
                            }
                        }
                    }
                }
                YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
                if (i13 == -1) {
                    n1vNRFSdQLLw0g.aXYSYCVY(obj2);
                } else {
                    n1vNRFSdQLLw0g.eszJ2B0a(obj2);
                }
                q1ORKN(i13);
        }
        ycaGN.eszJ2B0a("CA-158302", "PhoenixActivityRequestResultHandler when (actionName) else part result-> " + objOnActivityResult);
        obj3 = objOnActivityResult;
        lNd998wDUI84 = phoenixObservableHandler.dUI84();
        obj = obj3;
        n1vNRFSdQLLw0g = lNd998wDUI84;
        obj2 = obj;
        if (i13 != -1) {
            obj2 = obj;
            if (!Intrinsics.areEqual(strELbhX59K, "paytmPayment")) {
                obj2 = obj;
                if (!Intrinsics.areEqual(strELbhX59K, "paytmAddMoney")) {
                    obj2 = obj;
                    if (!Intrinsics.areEqual(strELbhX59K, "paytmYBLWallet")) {
                        obj2 = Boolean.FALSE;
                    }
                }
            }
        }
        YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "resultCode: " + i13 + " resultData: " + obj2);
        if (i13 == -1) {
            n1vNRFSdQLLw0g.aXYSYCVY(obj2);
        } else {
            n1vNRFSdQLLw0g.eszJ2B0a(obj2);
        }
        q1ORKN(i13);
    }

    public final void oZ7qYn(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixActivity Url Redirection", "redirectToExternalBrowser : " + str);
        Si.MY3jR.bsO5Vo(new Intent("android.intent.action.VIEW", Uri.parse(str)), activity, str);
    }

    public final void q1ORKN(int i10) {
        this.zDWsfFRp.remove(Integer.valueOf(i10));
    }

    public final by9d0b1.AAnYcst rjljd6i(boolean z10, int i10, String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.zDWsfFRp.put(Integer.valueOf(i10), actionName);
        YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "activity started with request code " + i10 + " from phoenix container with " + actionName + " & multiselect : " + z10);
        return this.eszJ2B0a.iQPti(z10);
    }

    public final void uTIfLNK0(N1vNRFSd fileHandler) {
        Intrinsics.checkNotNullParameter(fileHandler, "fileHandler");
        this.eLbhX59K = fileHandler;
    }

    public final void uYRSwDm(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        N1vNRFSd n1vNRFSd = this.eLbhX59K;
        if (n1vNRFSd != null) {
            n1vNRFSd.mTWLV(uri);
        }
    }

    public final void yxejkub(Intent intent, int i10, String actionName) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.zDWsfFRp.put(Integer.valueOf(i10), actionName);
        Oi.MY3jR.C0147MY3jR.eszJ2B0a(this.eszJ2B0a, intent, i10, 0, 4, null);
        YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "activity started with request code " + i10 + " from phoenix container");
    }

    public final Map zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final void zPJpxWz(String[] permissionToRequest, int i10) {
        Intrinsics.checkNotNullParameter(permissionToRequest, "permissionToRequest");
        this.eszJ2B0a.cYUiV(permissionToRequest, i10);
    }
}
