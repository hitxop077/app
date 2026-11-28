package net.one97.paytm.upi.transaction.mandate.utils;

import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MandateMpinHelper {
    public final p630uk.AAnYcst aXYSYCVY;
    public UpiSinglePspBankAccount dUI84;
    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;
    public p539rk.W7Cnq5 ivfTYNl;
    public MY3jR oZ7qYn;
    public String osx7Pl0E;
    public net.one97.paytm.upi.transaction.mandate.utils.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        ACTION_CHECK_BALANCE,
        ACTION_PAYMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements rk.W7Cnq5.XbU7b {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ CLRemoteResultReceiver vo5p9AUA;

        public LNd998w(CLRemoteResultReceiver cLRemoteResultReceiver, String str) {
            this.vo5p9AUA = cLRemoteResultReceiver;
            this.gmzPK = str;
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() throws Throwable {
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR;
            net.one97.paytm.pluginupi.common.network.XbU7b xbU7b = net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a;
            Context contextQLLw0g = MandateMpinHelper.this.qLLw0g();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR2 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR2 = null;
            }
            String strIvfTYNl = mY3jR2.ivfTYNl();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR3 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR3 = null;
            }
            String strRjljd6i = mY3jR3.rjljd6i();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR4 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR4 = null;
            }
            String strZPJpxWz = mY3jR4.zPJpxWz();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR5 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR5 = null;
            }
            String strOZ7qYn = mY3jR5.oZ7qYn();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR6 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR6 = null;
            }
            String strELbhX59K = mY3jR6.eLbhX59K();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR7 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR7 = null;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccountZDWsfFRp = mY3jR7.zDWsfFRp();
            String strWZvYQ = ZTkvew3.wZvYQ(upiSinglePspBankAccountZDWsfFRp != null ? upiSinglePspBankAccountZDWsfFRp.getMaskedAccountNumber() : null);
            if (strWZvYQ == null) {
                strWZvYQ = "";
            }
            CLRemoteResultReceiver cLRemoteResultReceiver = this.vo5p9AUA;
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR8 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR8 = null;
            }
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(mY3jR8.uTIfLNK0());
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR9 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR9 = null;
            }
            String strDUI84 = mY3jR9.dUI84();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR10 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR10 = null;
            }
            String strQLLw0g = mY3jR10.qLLw0g();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR11 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR11 = null;
            }
            String strQ1ORKN = mY3jR11.q1ORKN();
            String str = strWZvYQ;
            String str2 = this.gmzPK;
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR12 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR12 = null;
            }
            List listEszJ2B0a = mY3jR12.eszJ2B0a();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR13 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR13 = null;
            }
            String strAXYSYCVY = mY3jR13.aXYSYCVY();
            ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(NUIvmoc.Mandate.getType());
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR14 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR14 = null;
            }
            String strOsx7Pl0E = mY3jR14.osx7Pl0E();
            net.one97.paytm.upi.transaction.mandate.utils.MY3jR mY3jR15 = MandateMpinHelper.this.zDWsfFRp;
            if (mY3jR15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                mY3jR = null;
            } else {
                mY3jR = mY3jR15;
            }
            xbU7b.dUI84(contextQLLw0g, strIvfTYNl, strRjljd6i, strZPJpxWz, strOZ7qYn, strELbhX59K, str, cLRemoteResultReceiver, arrayListArrayListOf, strDUI84, strQLLw0g, strQ1ORKN, str2, listEszJ2B0a, strAXYSYCVY, arrayListArrayListOf2, strOsx7Pl0E, (262144 & 131072) != 0 ? false : mY3jR.uYRSwDm(), (262144 & 262144) != 0 ? false : false);
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
            throw new IllegalStateException("MandateMpinHelper:CL Services is null");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void bzHsCEa(String str, String str2);

        void oFBLnx7(Lx1jI lx1jI);

        void rtsRj();

        void vBYu1(ItX6BnZf itX6BnZf);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            String serviceResponse;
            MY3jR mY3jR = null;
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                MandateMpinHelper.this.rJCQt16("getNpciListKeys - list keys is null or empty response mis matched");
                MY3jR mY3jR2 = MandateMpinHelper.this.oZ7qYn;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                } else {
                    mY3jR = mY3jR2;
                }
                mY3jR.oFBLnx7(Lx1jI.LNd998w.eszJ2B0a);
                return;
            }
            ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
            if (respDetails == null || (serviceResponse = respDetails.getServiceResponse()) == null) {
                MandateMpinHelper mandateMpinHelper = MandateMpinHelper.this;
                mandateMpinHelper.rJCQt16("getNpciListKeys - list keys is null or empty");
                MY3jR mY3jR3 = mandateMpinHelper.oZ7qYn;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                } else {
                    mY3jR = mY3jR3;
                }
                mY3jR.oFBLnx7(Lx1jI.LNd998w.eszJ2B0a);
                return;
            }
            MandateMpinHelper mandateMpinHelper2 = MandateMpinHelper.this;
            mandateMpinHelper2.osx7Pl0E = serviceResponse;
            mandateMpinHelper2.rJCQt16("getNpciListKeys - list keys is null or empty");
            MY3jR mY3jR4 = mandateMpinHelper2.oZ7qYn;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                mY3jR = mY3jR4;
            }
            mY3jR.rtsRj();
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            MandateMpinHelper.this.rJCQt16("getNpciListKeys - list keys is null or empty response mis matched");
            MY3jR mY3jR = MandateMpinHelper.this.oZ7qYn;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                mY3jR = null;
            }
            mY3jR.oFBLnx7(Lx1jI.LNd998w.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ AAnYcst aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[AAnYcst.values().length];
                try {
                    iArr[AAnYcst.ACTION_CHECK_BALANCE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AAnYcst.ACTION_PAYMENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public RFQ3AA8(AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            MandateMpinHelper.this.rJCQt16("fetchToken - onSuccess");
            if (sFMiYa instanceof IMpOqqn) {
                IMpOqqn iMpOqqn = (IMpOqqn) sFMiYa;
                if (TextUtils.isEmpty(iMpOqqn.getUpiToken())) {
                    MandateMpinHelper.this.rJCQt16("fetchToken - onSuccess - upiToken is null or empty");
                    MY3jR mY3jR = MandateMpinHelper.this.oZ7qYn;
                    if (mY3jR == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listener");
                        mY3jR = null;
                    }
                    mY3jR.oFBLnx7(new Lx1jI.XbU7b(null));
                    return;
                }
                int i10 = MY3jR.eszJ2B0a[this.aXYSYCVY.ordinal()];
                if (i10 == 1) {
                    MandateMpinHelper.this.rJCQt16("MpinType.ACTION_CHECK_BALANCE");
                    MandateMpinHelper mandateMpinHelper = MandateMpinHelper.this;
                    String upiToken = iMpOqqn.getUpiToken();
                    Intrinsics.checkNotNullExpressionValue(upiToken, "getUpiToken(...)");
                    mandateMpinHelper.q1ORKN(upiToken);
                    return;
                }
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                MandateMpinHelper.this.rJCQt16("MpinType.ACTION_PAYMENT");
                MandateMpinHelper mandateMpinHelper2 = MandateMpinHelper.this;
                String upiToken2 = iMpOqqn.getUpiToken();
                Intrinsics.checkNotNullExpressionValue(upiToken2, "getUpiToken(...)");
                mandateMpinHelper2.uTIfLNK0(upiToken2);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String str;
            MY3jR mY3jR = null;
            MY3jR mY3jR2 = null;
            if (n1vNRFSd != null && Intrinsics.areEqual(n1vNRFSd.getmErrorCode(), p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
                MY3jR mY3jR3 = MandateMpinHelper.this.oZ7qYn;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                } else {
                    mY3jR = mY3jR3;
                }
                mY3jR.oFBLnx7(Lx1jI.HicDZW.eszJ2B0a);
                return;
            }
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null || !StringsKt.equals(str, "1006", true)) {
                MY3jR mY3jR4 = MandateMpinHelper.this.oZ7qYn;
                if (mY3jR4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    mY3jR4 = null;
                }
                mY3jR4.oFBLnx7(new Lx1jI.XbU7b(n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null));
                return;
            }
            ZTkvew3.rrOpSI();
            MY3jR mY3jR5 = MandateMpinHelper.this.oZ7qYn;
            if (mY3jR5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                mY3jR2 = mY3jR5;
            }
            mY3jR2.oFBLnx7(Lx1jI.RFQ3AA8.eszJ2B0a);
        }
    }

    public MandateMpinHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        p630uk.AAnYcst aAnYcstRjljd6i = Vj.MY3jR.rjljd6i(context, Vj.MY3jR.aXYSYCVY(context, null));
        Intrinsics.checkNotNullExpressionValue(aAnYcstRjljd6i, "provideUpiRegistrationRepository(...)");
        this.aXYSYCVY = aAnYcstRjljd6i;
        this.eLbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, context, null, 2, null);
        this.osx7Pl0E = "";
    }

    public final void jAM6dcNA(Bundle bundle) throws JSONException {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        MY3jR mY3jR = null;
        if (string != null && string.length() != 0) {
            MY3jR mY3jR2 = this.oZ7qYn;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                mY3jR = mY3jR2;
            }
            mY3jR.oFBLnx7(new Lx1jI.N1vNRFSd(string));
            return;
        }
        Serializable serializable = bundle.getSerializable("credBlocks");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) serializable;
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            JSONObject jSONObject = new JSONObject((String) value);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("credType", jSONObject.keys().next());
            map.put((String) key, jSONObject2.toString());
        }
        String str = "";
        for (Object obj2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            try {
                JSONObject jSONObject3 = new JSONObject((String) map.get((String) obj2));
                jSONObject3.toString();
                str = jSONObject3.getJSONObject("data").getString("code") + "," + jSONObject3.getJSONObject("data").getString("ki") + "," + jSONObject3.getJSONObject("data").getString("encryptedBase64String");
                jSONObject3.getJSONObject("data").getString("encryptedBase64String");
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
                MY3jR mY3jR3 = this.oZ7qYn;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    mY3jR3 = null;
                }
                mY3jR3.oFBLnx7(new Lx1jI.N1vNRFSd("Error fetching MPIN"));
            }
        }
        if (TextUtils.isEmpty(str)) {
            MY3jR mY3jR4 = this.oZ7qYn;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                mY3jR = mY3jR4;
            }
            mY3jR.oFBLnx7(new Lx1jI.N1vNRFSd("Error fetching MPIN"));
            return;
        }
        MY3jR mY3jR5 = this.oZ7qYn;
        if (mY3jR5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            mY3jR5 = null;
        }
        mY3jR5.bzHsCEa(str, null);
    }

    public final void mTWLV(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.oZ7qYn = listener;
        this.ivfTYNl = p539rk.W7Cnq5.rJCQt16(this.eszJ2B0a, new XbU7b());
        yxejkub();
    }

    public final void q1ORKN(String str) {
        rJCQt16("getMpinForCheckBalance " + str);
        final String strFIz14cTt = ZTkvew3.fIz14cTt();
        final Handler handler = new Handler();
        CLRemoteResultReceiver cLRemoteResultReceiver = new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper$getMpinForCheckBalance$clRemoteResultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
                String strZPJpxWz;
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                super.onReceiveResult(resultCode, resultData);
                if (resultCode != 3) {
                    MandateMpinHelper mandateMpinHelper = this.njNibPNp;
                    String str2 = strFIz14cTt;
                    Intrinsics.checkNotNull(str2);
                    mandateMpinHelper.rtsRj(resultData, str2);
                    return;
                }
                MandateMpinHelper.MY3jR mY3jR = this.njNibPNp.oZ7qYn;
                MY3jR mY3jR2 = null;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    mY3jR = null;
                }
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                UpiSinglePspBankAccount upiSinglePspBankAccountZDWsfFRp = this.njNibPNp.dUI84;
                if (upiSinglePspBankAccountZDWsfFRp == null) {
                    if (this.njNibPNp.zDWsfFRp != null) {
                        MY3jR mY3jR3 = this.njNibPNp.zDWsfFRp;
                        if (mY3jR3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                            mY3jR3 = null;
                        }
                        upiSinglePspBankAccountZDWsfFRp = mY3jR3.zDWsfFRp();
                    } else {
                        upiSinglePspBankAccountZDWsfFRp = null;
                    }
                }
                if (this.njNibPNp.zDWsfFRp != null) {
                    MY3jR mY3jR4 = this.njNibPNp.zDWsfFRp;
                    if (mY3jR4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                    } else {
                        mY3jR2 = mY3jR4;
                    }
                    strZPJpxWz = mY3jR2.zPJpxWz();
                } else {
                    strZPJpxWz = "";
                }
                mY3jR.vBYu1(upiUtilsKT.dhljW(upiSinglePspBankAccountZDWsfFRp, strZPJpxWz));
            }
        });
        p539rk.W7Cnq5 w7Cnq5 = this.ivfTYNl;
        if (w7Cnq5 != null) {
            w7Cnq5.rtsRj(strFIz14cTt, this.osx7Pl0E, str, 0, this.dUI84, null, cLRemoteResultReceiver);
        }
    }

    public final Context qLLw0g() {
        return this.eszJ2B0a;
    }

    public final void rtsRj(Bundle bundle, String str) throws JSONException {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        MY3jR mY3jR = null;
        if (string != null && string.length() != 0) {
            MY3jR mY3jR2 = this.oZ7qYn;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                mY3jR = mY3jR2;
            }
            mY3jR.oFBLnx7(new Lx1jI.N1vNRFSd(string));
            return;
        }
        Serializable serializable = bundle.getSerializable("credBlocks");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) serializable;
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            JSONObject jSONObject = new JSONObject((String) value);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("credType", jSONObject.keys().next());
            map.put((String) key, jSONObject2.toString());
        }
        String str2 = "";
        for (Object obj2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            try {
                JSONObject jSONObject3 = new JSONObject((String) map.get((String) obj2));
                jSONObject3.toString();
                str2 = jSONObject3.getJSONObject("data").getString("code") + "," + jSONObject3.getJSONObject("data").getString("ki") + "," + jSONObject3.getJSONObject("data").getString("encryptedBase64String");
                jSONObject3.getJSONObject("data").getString("encryptedBase64String");
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
                MY3jR mY3jR3 = this.oZ7qYn;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    mY3jR3 = null;
                }
                mY3jR3.oFBLnx7(new Lx1jI.N1vNRFSd("Error fetching MPIN"));
            }
        }
        if (TextUtils.isEmpty(str2)) {
            MY3jR mY3jR4 = this.oZ7qYn;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                mY3jR = mY3jR4;
            }
            mY3jR.oFBLnx7(new Lx1jI.N1vNRFSd("Error fetching MPIN"));
            return;
        }
        MY3jR mY3jR5 = this.oZ7qYn;
        if (mY3jR5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            mY3jR = mY3jR5;
        }
        mY3jR.bzHsCEa(str2, str);
    }

    public final void uTIfLNK0(String str) {
        rJCQt16("getMpinForPayment " + str);
        final Handler handler = new Handler();
        p539rk.W7Cnq5.rJCQt16(this.eszJ2B0a, new LNd998w(new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper$getMpinForPayment$clRemoteResultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
                String strZPJpxWz;
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                super.onReceiveResult(resultCode, resultData);
                if (resultCode != 3) {
                    this.njNibPNp.jAM6dcNA(resultData);
                    return;
                }
                MandateMpinHelper.MY3jR mY3jR = this.njNibPNp.oZ7qYn;
                MY3jR mY3jR2 = null;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    mY3jR = null;
                }
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                UpiSinglePspBankAccount upiSinglePspBankAccountZDWsfFRp = this.njNibPNp.dUI84;
                if (upiSinglePspBankAccountZDWsfFRp == null) {
                    if (this.njNibPNp.zDWsfFRp != null) {
                        MY3jR mY3jR3 = this.njNibPNp.zDWsfFRp;
                        if (mY3jR3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                            mY3jR3 = null;
                        }
                        upiSinglePspBankAccountZDWsfFRp = mY3jR3.zDWsfFRp();
                    } else {
                        upiSinglePspBankAccountZDWsfFRp = null;
                    }
                }
                if (this.njNibPNp.zDWsfFRp != null) {
                    MY3jR mY3jR4 = this.njNibPNp.zDWsfFRp;
                    if (mY3jR4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commonLibInput");
                    } else {
                        mY3jR2 = mY3jR4;
                    }
                    strZPJpxWz = mY3jR2.zPJpxWz();
                } else {
                    strZPJpxWz = "";
                }
                mY3jR.vBYu1(upiUtilsKT.dhljW(upiSinglePspBankAccountZDWsfFRp, strZPJpxWz));
            }
        }), str));
    }

    public final void uYRSwDm(net.one97.paytm.upi.transaction.mandate.utils.MY3jR commonLibInput) {
        Intrinsics.checkNotNullParameter(commonLibInput, "commonLibInput");
        rJCQt16("getMpinForPayment");
        this.zDWsfFRp = commonLibInput;
        zPJpxWz(AAnYcst.ACTION_PAYMENT);
    }

    public final void yxejkub() {
        rJCQt16("getNpciListKeys");
        net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(this.eLbhX59K, new N1vNRFSd(), "getUpiListKeys", "", null, 8, null);
    }

    public final void zPJpxWz(AAnYcst aAnYcst) {
        rJCQt16("fetchToken - " + aAnYcst);
        net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(this.eLbhX59K, new RFQ3AA8(aAnYcst), "fetchToken", "", null, 8, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements rk.W7Cnq5.XbU7b {
        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
        }
    }

    public final void rJCQt16(String str) {
    }
}
