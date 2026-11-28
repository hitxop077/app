package Nl;

import Ml.JQAVH;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.model.CJRIllegalCodeError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.ErrorUtility;
import com.paytm.network.utils.GzipUtils;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRCartStatus;
import net.one97.paytm.recharge.common.utils.BgOcqi;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.common.utils.I1KGSb0S;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd extends Ml.MY3jR {
    public final String dNE3s;
    public final String fdmP9GD;
    public final Object i2VlO;
    public final String pz7TsV;
    public final JQAVH vskcqLTQ;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[NetworkCustomError.ErrorType.values().length];
            try {
                iArr[NetworkCustomError.ErrorType.TimeOutError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.AuthFailureError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.NoConnectionError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.ParsingError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.InvalidArgumentError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(String tag, JQAVH listener, String str, String screenName, Object obj) {
        super(listener, tag, obj);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.fdmP9GD = tag;
        this.vskcqLTQ = listener;
        this.pz7TsV = str;
        this.dNE3s = screenName;
        this.i2VlO = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final void eszJ2B0a(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        p451om.AAnYcst aAnYcst;
        if (obj instanceof p451om.AAnYcst) {
            aAnYcst = (p451om.AAnYcst) obj;
        } else if (obj instanceof HashMap) {
            Object obj2 = ((Map) obj).get("hawkEyeModel");
            if (obj2 instanceof p451om.AAnYcst) {
                aAnYcst = (p451om.AAnYcst) obj2;
            } else {
                aAnYcst = null;
            }
        } else {
            aAnYcst = null;
        }
        if (aAnYcst != null) {
            NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
            int i11 = errorType == null ? -1 : MY3jR.eszJ2B0a[errorType.ordinal()];
            if (i11 == 1) {
                aAnYcst.rtsRj(p451om.N1vNRFSd.TIMEOUT);
                p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i != null) {
                    lNd998wRjljd6i.q1ORKN("TIMEOUT");
                }
            } else if (i11 == 2) {
                aAnYcst.rtsRj(p451om.N1vNRFSd.AUTH);
                BgOcqi.ivfTYNl(true);
                p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i2 != null) {
                    lNd998wRjljd6i2.q1ORKN(ErrorUtility.AUTH);
                }
            } else if (i11 == 3) {
                aAnYcst.rtsRj(p451om.N1vNRFSd.NO_CONNECTION);
                p451om.LNd998w lNd998wRjljd6i3 = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i3 != null) {
                    lNd998wRjljd6i3.q1ORKN("NO_CONNECTION");
                }
            } else if (i11 == 4) {
                aAnYcst.rtsRj(p451om.N1vNRFSd.PARSING);
                p451om.LNd998w lNd998wRjljd6i4 = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i4 != null) {
                    lNd998wRjljd6i4.q1ORKN("PARSING");
                }
            } else if (i11 == 5) {
                aAnYcst.rtsRj(p451om.N1vNRFSd.INVALID_ARG);
                p451om.LNd998w lNd998wRjljd6i5 = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i5 != null) {
                    lNd998wRjljd6i5.q1ORKN("INVALID_ARG");
                }
            }
            p451om.LNd998w lNd998wRjljd6i6 = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i6 != null) {
                lNd998wRjljd6i6.oyaOvpOs(str);
            }
            aAnYcst.rJCQt16(String.valueOf(i10));
            if (!TextUtils.isEmpty(networkCustomError != null ? networkCustomError.getAlertMessage() : null)) {
                aAnYcst.jAM6dcNA(networkCustomError != null ? networkCustomError.getAlertMessage() : null);
            }
        }
        this.vskcqLTQ.pz7TsV(str, i10, iJRPaytmDataModel, networkCustomError, obj);
    }

    @Override // Ml.MY3jR, Ml.JQAVH
    public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        NetworkResponse networkResponse;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (networkCustomError != null) {
            try {
                networkResponse = networkCustomError.networkResponse;
            } catch (Exception e10) {
                e10.getMessage();
                eszJ2B0a(tag, i10, iJRPaytmDataModel, networkCustomError, this.i2VlO);
            }
        } else {
            networkResponse = null;
        }
        String str = "";
        if (networkResponse != null && (bArr = networkCustomError.networkResponse.data) != null) {
            if (Intrinsics.areEqual("", "gzip")) {
                Reader readerConvertReader = GzipUtils.convertReader(bArr);
                if (readerConvertReader != null) {
                    str = GzipUtils.convertString(readerConvertReader);
                }
            } else {
                Intrinsics.checkNotNull(bArr);
                str = new String(bArr, Charsets.UTF_8);
            }
        }
        String str2 = str;
        try {
            if (i10 != 401 && i10 != 410 && i10 != 412 && i10 != 499) {
                switch (i10) {
                    case 502:
                    case 503:
                    case 504:
                        break;
                    default:
                        new CJRIllegalCodeError();
                        CJRIllegalCodeError cJRIllegalCodeError = (CJRIllegalCodeError) new Gson().fromJson(str2, CJRIllegalCodeError.class);
                        NetworkCustomError networkCustomError2 = new NetworkCustomError(networkCustomError != null ? networkCustomError.networkResponse : null, SFMiYa.FAILURE_ERROR);
                        if (networkCustomError != null) {
                            EY5bX.osx7Pl0E(networkCustomError2, networkCustomError);
                        }
                        if ((cJRIllegalCodeError != null ? cJRIllegalCodeError.getAdditionalInfo() : null) != null) {
                            networkCustomError2.setUniqueReference(cJRIllegalCodeError.getAdditionalInfo().getConfirmationFlag());
                            if (cJRIllegalCodeError.getStatusError() != null && cJRIllegalCodeError.getStatusError().getmMessage() != null) {
                                networkCustomError2.setAlertMessage(cJRIllegalCodeError.getStatusError().getmMessage().getMessage());
                                networkCustomError2.setmAlertTitle(cJRIllegalCodeError.getStatusError().getmMessage().getTitle());
                            }
                            eszJ2B0a(tag, i10, iJRPaytmDataModel, networkCustomError2, this.i2VlO);
                            return;
                        }
                        new CJRIllegalCodeError();
                        CJRIllegalCodeError cJRIllegalCodeError2 = (CJRIllegalCodeError) new Gson().fromJson(str2, CJRIllegalCodeError.class);
                        if (cJRIllegalCodeError2 == null || cJRIllegalCodeError2.getStatusError() == null || cJRIllegalCodeError2.getStatusError().getmResult() == null || !StringsKt.equals(cJRIllegalCodeError2.getStatusError().getmResult(), "failure", true)) {
                            throw new I1KGSb0S(str2);
                        }
                        if (cJRIllegalCodeError2.getStatusError() != null && cJRIllegalCodeError2.getStatusError().getmMessage() != null) {
                            networkCustomError2.setAlertMessage(cJRIllegalCodeError2.getStatusError().getmMessage().getMessage());
                            networkCustomError2.setmAlertTitle(cJRIllegalCodeError2.getStatusError().getmMessage().getTitle());
                        }
                        eszJ2B0a(tag, i10, iJRPaytmDataModel, networkCustomError2, this.i2VlO);
                        return;
                }
            }
            throw new I1KGSb0S(str2);
        } catch (I1KGSb0S unused) {
            new CJRIllegalCodeError();
            CJRIllegalCodeError cJRIllegalCodeError3 = (CJRIllegalCodeError) new Gson().fromJson(str2, CJRIllegalCodeError.class);
            NetworkCustomError networkCustomError3 = new NetworkCustomError(networkCustomError != null ? networkCustomError.networkResponse : null, String.valueOf(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()) : null));
            if (networkCustomError != null) {
                EY5bX.osx7Pl0E(networkCustomError3, networkCustomError);
            }
            if (cJRIllegalCodeError3 != null && cJRIllegalCodeError3.getStatusError() != null && cJRIllegalCodeError3.getStatusError().getmMessage() != null) {
                networkCustomError3.setAlertMessage(cJRIllegalCodeError3.getStatusError().getmMessage().getMessage());
                networkCustomError3.setmAlertTitle(cJRIllegalCodeError3.getStatusError().getmMessage().getTitle());
            } else if (cJRIllegalCodeError3 != null && !TextUtils.isEmpty(cJRIllegalCodeError3.getError()) && StringsKt.equals(cJRIllegalCodeError3.getError(), "true", true) && !TextUtils.isEmpty(cJRIllegalCodeError3.getError_message())) {
                networkCustomError3.setAlertMessage(cJRIllegalCodeError3.getError_message());
            } else if (cJRIllegalCodeError3 != null && !TextUtils.isEmpty(cJRIllegalCodeError3.getError())) {
                networkCustomError3.setAlertMessage(cJRIllegalCodeError3.getError());
            }
            eszJ2B0a(tag, i10, iJRPaytmDataModel, networkCustomError3, this.i2VlO);
        } catch (Exception e11) {
            e11.getMessage();
            eszJ2B0a(tag, i10, iJRPaytmDataModel, networkCustomError, this.i2VlO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    @Override // Ml.MY3jR, Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        p451om.AAnYcst aAnYcst;
        p451om.LNd998w lNd998wRjljd6i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (obj instanceof p451om.AAnYcst) {
            aAnYcst = (p451om.AAnYcst) obj;
        } else if (obj instanceof HashMap) {
            Object obj2 = ((Map) obj).get("hawkEyeModel");
            if (obj2 instanceof p451om.AAnYcst) {
                aAnYcst = (p451om.AAnYcst) obj2;
            } else {
                aAnYcst = null;
            }
        } else {
            aAnYcst = null;
        }
        if (aAnYcst != null && (lNd998wRjljd6i = aAnYcst.rjljd6i()) != null) {
            lNd998wRjljd6i.oyaOvpOs(tag);
        }
        if (iJRPaytmDataModel instanceof CJRRechargeCart) {
            CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) iJRPaytmDataModel;
            CJRCartStatus cartStatus = cJRRechargeCart.getCartStatus();
            if (StringsKt.equals("SUCCESS", cartStatus != null ? cartStatus.getResult() : null, true)) {
                Bundle bundleOsx7Pl0E = ZQB7k.osx7Pl0E(ZQB7k.eszJ2B0a, null, cJRRechargeCart, false, true, 5, null);
                boolean z10 = bundleOsx7Pl0E.getBoolean("extra.has.error");
                String string = bundleOsx7Pl0E.getString("extra.error.msg");
                String string2 = bundleOsx7Pl0E.getString("extra.error.code");
                if (z10 && aAnYcst != null) {
                    aAnYcst.jAM6dcNA(string);
                    aAnYcst.rtsRj(p451om.N1vNRFSd.VERIFY_200);
                    p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
                    if (lNd998wRjljd6i2 != null) {
                        lNd998wRjljd6i2.q1ORKN("VERIFY_200");
                    }
                    p451om.LNd998w lNd998wRjljd6i3 = aAnYcst.rjljd6i();
                    if (lNd998wRjljd6i3 != null) {
                        lNd998wRjljd6i3.n84TFkA9(string2);
                    }
                }
            }
        }
        this.vskcqLTQ.sisiEl(tag, iJRPaytmDataModel, obj);
    }
}
