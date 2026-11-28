package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import java.io.Reader;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EIrKRl7y implements HQRREN, SKLHgO6 {
    public Gson gmzPK;
    public final HQRREN njNibPNp;
    public final SKLHgO6 vo5p9AUA;

    public EIrKRl7y(HQRREN hqrren, SKLHgO6 sKLHgO6) {
        this.njNibPNp = hqrren;
        this.vo5p9AUA = sKLHgO6;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x0012, B:9:0x0018, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:20:0x0035, B:22:0x003d, B:24:0x0049, B:25:0x004e), top: B:121:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003d A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x0012, B:9:0x0018, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:20:0x0035, B:22:0x003d, B:24:0x0049, B:25:0x004e), top: B:121:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0049 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x0012, B:9:0x0018, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:20:0x0035, B:22:0x003d, B:24:0x0049, B:25:0x004e), top: B:121:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x0012, B:9:0x0018, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:20:0x0035, B:22:0x003d, B:24:0x0049, B:25:0x004e), top: B:121:0x0012 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.paytmbank.walletnew.HQRREN
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
        Map<String, String> map;
        String str;
        byte[] bArr;
        Reader readerConvertReader;
        PBNetworkResponse networkResponse;
        this.gmzPK = new Gson();
        if (this.njNibPNp == null) {
            return;
        }
        PBNetworkDataModel pBNetworkDataModel2 = null;
        String str2 = "";
        if (pBNetworkDataModel != null) {
            try {
                PBNetworkResponse networkResponse2 = pBNetworkDataModel.getNetworkResponse();
                if (networkResponse2 == null || (map = networkResponse2.headers) == null || (str = map.get("Content-Encoding")) == null) {
                    str = "";
                }
                if (pBNetworkDataModel != null || (networkResponse = pBNetworkDataModel.getNetworkResponse()) == null) {
                    bArr = null;
                } else {
                    bArr = networkResponse.data;
                }
                if (bArr != null) {
                    if (Intrinsics.areEqual(str, "gzip")) {
                        readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkDataModel.getNetworkResponse().data);
                        if (readerConvertReader != null) {
                            str2 = PBNetworkGzipUtils.convertString(readerConvertReader);
                        }
                    } else {
                        Intrinsics.checkNotNull(pBNetworkDataModel);
                        byte[] data = pBNetworkDataModel.getNetworkResponse().data;
                        Intrinsics.checkNotNullExpressionValue(data, "data");
                        str2 = new String(data, Charsets.UTF_8);
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            str = "";
            if (pBNetworkDataModel != null) {
                bArr = null;
            } else {
                bArr = null;
            }
            if (bArr != null) {
                if (Intrinsics.areEqual(str, "gzip")) {
                    readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkDataModel.getNetworkResponse().data);
                    if (readerConvertReader != null) {
                        str2 = PBNetworkGzipUtils.convertString(readerConvertReader);
                    }
                } else {
                    Intrinsics.checkNotNull(pBNetworkDataModel);
                    byte[] data2 = pBNetworkDataModel.getNetworkResponse().data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    str2 = new String(data2, Charsets.UTF_8);
                }
            }
        }
        if (pBNetworkDataModel instanceof FgkUs1) {
            Gson gson = this.gmzPK;
            FgkUs1 fgkUs1 = gson != null ? (FgkUs1) gson.fromJson(str2, FgkUs1.class) : null;
            if (fgkUs1 != null) {
                int i10 = ((FgkUs1) pBNetworkDataModel).getNetworkResponse().statusCode;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10);
                fgkUs1.a(sb2.toString());
            }
            this.njNibPNp.onResponse(fgkUs1);
            return;
        }
        if (pBNetworkDataModel instanceof TEyEX) {
            Gson gson2 = this.gmzPK;
            this.njNibPNp.onResponse(gson2 != null ? (TEyEX) gson2.fromJson(str2, TEyEX.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof QpOuCt) {
            Gson gson3 = this.gmzPK;
            this.njNibPNp.onResponse(gson3 != null ? (QpOuCt) gson3.fromJson(str2, QpOuCt.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof WhHljYR) {
            Gson gson4 = this.gmzPK;
            this.njNibPNp.onResponse(gson4 != null ? (WhHljYR) gson4.fromJson(str2, WhHljYR.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof ZTg5voY) {
            Gson gson5 = this.gmzPK;
            this.njNibPNp.onResponse(gson5 != null ? (ZTg5voY) gson5.fromJson(str2, ZTg5voY.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof N5qkh45) {
            Gson gson6 = this.gmzPK;
            this.njNibPNp.onResponse(gson6 != null ? (N5qkh45) gson6.fromJson(str2, N5qkh45.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof S104V) {
            Gson gson7 = this.gmzPK;
            this.njNibPNp.onResponse(gson7 != null ? (S104V) gson7.fromJson(str2, S104V.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof Nk9Eio) {
            Gson gson8 = this.gmzPK;
            this.njNibPNp.onResponse(gson8 != null ? (Nk9Eio) gson8.fromJson(str2, Nk9Eio.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof QYn9P) {
            Gson gson9 = this.gmzPK;
            this.njNibPNp.onResponse(gson9 != null ? (QYn9P) gson9.fromJson(str2, QYn9P.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof CkkwHOY) {
            Gson gson10 = this.gmzPK;
            this.njNibPNp.onResponse(gson10 != null ? (CkkwHOY) gson10.fromJson(str2, CkkwHOY.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof YbGGyk) {
            Gson gson11 = this.gmzPK;
            this.njNibPNp.onResponse(gson11 != null ? (YbGGyk) gson11.fromJson(str2, YbGGyk.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof SpendAnalyticsResponse) {
            Gson gson12 = this.gmzPK;
            this.njNibPNp.onResponse(gson12 != null ? (SpendAnalyticsResponse) gson12.fromJson(str2, SpendAnalyticsResponse.class) : null);
            return;
        }
        if (pBNetworkDataModel instanceof AllTagsResponse) {
            Gson gson13 = this.gmzPK;
            this.njNibPNp.onResponse(gson13 != null ? (AllTagsResponse) gson13.fromJson(str2, AllTagsResponse.class) : null);
        } else {
            if (pBNetworkDataModel instanceof UpdateTagsResponse) {
                Gson gson14 = this.gmzPK;
                this.njNibPNp.onResponse(gson14 != null ? (UpdateTagsResponse) gson14.fromJson(str2, UpdateTagsResponse.class) : null);
                return;
            }
            HQRREN hqrren = this.njNibPNp;
            Gson gson15 = this.gmzPK;
            if (gson15 != null) {
                pBNetworkDataModel2 = (PBNetworkDataModel) gson15.fromJson(str2, (Class) (pBNetworkDataModel != null ? pBNetworkDataModel.getClass() : null));
            }
            hqrren.onResponse(pBNetworkDataModel2);
        }
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        Object obj;
        SKLHgO6 sKLHgO6 = this.vo5p9AUA;
        if (sKLHgO6 == null) {
            return;
        }
        PBNetworkResponse pBNetworkResponse = pBNetworkCustomError != null ? pBNetworkCustomError.networkResponse : null;
        if (pBNetworkResponse == null) {
            sKLHgO6.onErrorResponse(i10, pBNetworkDataModel, pBNetworkCustomError);
            return;
        }
        int i11 = pBNetworkResponse.statusCode;
        String str = pBNetworkResponse.headers.get("Content-Encoding");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (pBNetworkResponse.data != null) {
            if (Intrinsics.areEqual(str, "gzip")) {
                Reader readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkResponse.data);
                if (readerConvertReader != null) {
                    str2 = PBNetworkGzipUtils.convertString(readerConvertReader);
                }
            } else {
                byte[] data = pBNetworkResponse.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                str2 = new String(data, Charsets.UTF_8);
            }
        }
        if (i11 == 401 || i11 == 410 || i11 == 480 || i11 == 753) {
            this.vo5p9AUA.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if (pBNetworkDataModel instanceof NKFpu) {
                Gson gson = this.gmzPK;
                obj = gson != null ? (NKFpu) gson.fromJson(str2, NKFpu.class) : null;
                HQRREN hqrren = this.njNibPNp;
                Intrinsics.checkNotNull(hqrren);
                hqrren.onResponse(obj);
                return;
            }
            if (pBNetworkDataModel instanceof YqpZFz) {
                Gson gson2 = this.gmzPK;
                obj = gson2 != null ? (YqpZFz) gson2.fromJson(str2, YqpZFz.class) : null;
                HQRREN hqrren2 = this.njNibPNp;
                Intrinsics.checkNotNull(hqrren2);
                hqrren2.onResponse(obj);
                return;
            }
            if (this.vo5p9AUA != null) {
                byte[] data2 = pBNetworkCustomError.getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                new String(data2, Charsets.UTF_8);
                this.vo5p9AUA.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
            }
        } catch (Exception unused) {
            SKLHgO6 sKLHgO7 = this.vo5p9AUA;
            if (sKLHgO7 != null) {
                sKLHgO7.onErrorResponse(i11, pBNetworkDataModel, pBNetworkCustomError);
            }
        }
    }
}
