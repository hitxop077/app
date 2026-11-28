package G8;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.paymentsBank.utils.PBUtils;
import java.io.Reader;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class DuA2vx implements AAnYcst, EzDLb {
    public static final MY3jR gmzPK = new MY3jR(null);
    public final AAnYcst njNibPNp;
    public final EzDLb vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public DuA2vx(AAnYcst aAnYcst, EzDLb ezDLb) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = ezDLb;
    }

    public final boolean eszJ2B0a(PBNetworkDataModel pBNetworkDataModel) {
        return (pBNetworkDataModel instanceof ArqY6z) || (pBNetworkDataModel instanceof IMpOqqn) || (pBNetworkDataModel instanceof ROakya);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    @Override // G8.EzDLb
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        PBNetworkResponse pBNetworkResponse;
        String str;
        Intrinsics.checkNotNull(pBNetworkDataModel);
        if ((pBNetworkCustomError != null ? pBNetworkCustomError.networkResponse : null) != null) {
            pBNetworkResponse = pBNetworkCustomError.networkResponse;
            Intrinsics.checkNotNull(pBNetworkResponse, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkResponse");
        } else {
            pBNetworkResponse = null;
        }
        if (pBNetworkResponse == null) {
            EzDLb ezDLb = this.vo5p9AUA;
            if (ezDLb != null) {
                ezDLb.onErrorResponse(i10, pBNetworkDataModel, pBNetworkCustomError);
                return;
            }
            return;
        }
        int i11 = pBNetworkResponse.statusCode;
        Map<String, String> map = pBNetworkResponse.headers;
        String str2 = map != null ? map.get("Content-Encoding") : null;
        if (pBNetworkResponse.data == null) {
            str = "";
        } else if (str2 == null || !Intrinsics.areEqual(str2, "gzip")) {
            byte[] data = pBNetworkResponse.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            str = new String(data, Charsets.UTF_8);
        } else {
            Reader readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkResponse.data);
            if (readerConvertReader != null) {
                str = PBNetworkGzipUtils.convertString(readerConvertReader);
            } else {
                str = "";
            }
        }
        if (i11 == 401 || i11 == 410 || i11 == 480 || i11 == 753) {
            EzDLb ezDLb2 = this.vo5p9AUA;
            Intrinsics.checkNotNull(ezDLb2);
            ezDLb2.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            EzDLb ezDLb3 = this.vo5p9AUA;
            if (ezDLb3 != null) {
                ezDLb3.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
                return;
            }
            return;
        }
        try {
            Gson gson = new Gson();
            if (PBUtils.INSTANCE.handleResponse(pBNetworkDataModel)) {
                AAnYcst aAnYcst = this.njNibPNp;
                if (aAnYcst != null) {
                    Object objFromJson = gson.fromJson(str, (Class<Object>) pBNetworkDataModel.getClass());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    aAnYcst.onResponse(objFromJson);
                    return;
                }
                return;
            }
            if (!eszJ2B0a(pBNetworkDataModel)) {
                EzDLb ezDLb4 = this.vo5p9AUA;
                if (ezDLb4 != null) {
                    ezDLb4.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            }
            PBNetworkDataModel pBNetworkDataModel2 = (PBNetworkDataModel) gson.fromJson(str, (Class) pBNetworkDataModel.getClass());
            try {
                AAnYcst aAnYcst2 = this.njNibPNp;
                if (aAnYcst2 != null) {
                    aAnYcst2.onResponse(pBNetworkDataModel2);
                }
            } catch (Exception unused) {
                pBNetworkDataModel = pBNetworkDataModel2;
                EzDLb ezDLb5 = this.vo5p9AUA;
                if (ezDLb5 != null) {
                    ezDLb5.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } catch (Exception unused2) {
        }
    }

    @Override // G8.AAnYcst
    public void onResponse(Object obj) {
        PBNetworkDataModel pBNetworkDataModel;
        Reader readerConvertReader;
        Gson gson = new Gson();
        String strConvertString = "";
        if (this.njNibPNp == null) {
            return;
        }
        try {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkDataModel");
            pBNetworkDataModel = (PBNetworkDataModel) obj;
            try {
                Map<String, String> map = pBNetworkDataModel.getNetworkResponse().headers;
                String str = map != null ? map.get("Content-Encoding") : null;
                if (pBNetworkDataModel.getNetworkResponse().data != null && str != null && Intrinsics.areEqual(str, "gzip") && (readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkDataModel.getNetworkResponse().data)) != null) {
                    strConvertString = PBNetworkGzipUtils.convertString(readerConvertReader);
                }
            } catch (Exception e10) {
                e = e10;
                e.getMessage();
            }
        } catch (Exception e11) {
            e = e11;
            pBNetworkDataModel = null;
        }
        if (!TextUtils.isEmpty(strConvertString)) {
            Object objFromJson = gson.fromJson(strConvertString, (Class<Object>) (obj != null ? obj.getClass() : null));
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkDataModel");
            pBNetworkDataModel = (PBNetworkDataModel) objFromJson;
        }
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst == null || pBNetworkDataModel == null) {
            return;
        }
        aAnYcst.onResponse(pBNetworkDataModel);
    }
}
