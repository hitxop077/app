package com.paytmbank.networkmodule;

import android.content.Context;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCacheMatrices;
import com.paytmbank.networkmodule.model.PBNetworkConnectionMatrices;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkHeader;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkConstants;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FsJiNjAN {
    public final PBNetworkModuleErrorInterface aXYSYCVY;
    public boolean bsO5Vo;
    public boolean c1pvtY;
    public final String dUI84;
    public PBNetworkCustomError eImdmIyv;
    public PBNetworkDataModel eLbhX59K;
    public final QLaNltKD eTQUrp;
    public final PBNetworkCommonApiListener eszJ2B0a;
    public String ivfTYNl;
    public final PBNetworkRetryPolicy jAM6dcNA;
    public final CWlPQz9u mK94T;
    public final PBCommonNetworkCall.UserFacing mTWLV;
    public PBNetworkConnectionMatrices n84TFkA9;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public QChIE25g oyaOvpOs;
    public final PBCommonNetworkCall.MethodType q1ORKN;
    public final boolean qLLw0g;
    public Map rJCQt16;
    public final String rjljd6i;
    public final PBCommonNetworkCall rtsRj;
    public boolean sMxPLer;
    public String uTIfLNK0;
    public String uYRSwDm;
    public final String yxejkub;
    public final Context zDWsfFRp;
    public final String zPJpxWz;

    public FsJiNjAN(PBNetworkCommonApiListener apiListener, PBNetworkModuleErrorInterface pBNetworkModuleErrorInterface, PBNetworkDataModel pBNetworkDataModel, Context context, String str, boolean z10, String str2, String str3, String str4, String str5, boolean z11, PBCommonNetworkCall.MethodType methodType, String xAppRID, String str6, String str7, PBCommonNetworkCall.UserFacing userFacing, Map mRequestHeaders, PBNetworkRetryPolicy mRetryPolicy, PBCommonNetworkCall pBCommonNetworkCall) {
        Intrinsics.checkNotNullParameter("Cronet", "libraryUsed");
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(xAppRID, "xAppRID");
        Intrinsics.checkNotNullParameter(mRequestHeaders, "mRequestHeaders");
        Intrinsics.checkNotNullParameter(mRetryPolicy, "mRetryPolicy");
        this.eszJ2B0a = apiListener;
        this.aXYSYCVY = pBNetworkModuleErrorInterface;
        this.eLbhX59K = pBNetworkDataModel;
        this.zDWsfFRp = context;
        this.ivfTYNl = str;
        this.osx7Pl0E = z10;
        this.dUI84 = str2;
        this.oZ7qYn = str3;
        this.rjljd6i = str4;
        this.zPJpxWz = str5;
        this.qLLw0g = z11;
        this.q1ORKN = methodType;
        this.uTIfLNK0 = xAppRID;
        this.uYRSwDm = str6;
        this.yxejkub = str7;
        this.mTWLV = userFacing;
        this.rJCQt16 = mRequestHeaders;
        this.jAM6dcNA = mRetryPolicy;
        this.rtsRj = pBCommonNetworkCall;
        this.mK94T = new CWlPQz9u(this);
        this.eTQUrp = new QLaNltKD(this);
    }

    public static final void eLbhX59K(FsJiNjAN fsJiNjAN) {
        Integer num;
        Integer num2;
        PBNetworkResponse networkResponse;
        PBNetworkConnectionMatrices pBNetworkConnectionMatrices;
        synchronized (fsJiNjAN) {
            try {
                if (fsJiNjAN.sMxPLer && fsJiNjAN.bsO5Vo && fsJiNjAN.aXYSYCVY != null && !Intrinsics.areEqual(fsJiNjAN.yxejkub, PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString())) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("network_library_name", "Cronet");
                    QChIE25g qChIE25g = fsJiNjAN.oyaOvpOs;
                    map.put("protocol", String.valueOf(qChIE25g != null ? qChIE25g.oZ7qYn : null));
                    map.put("screen_name", String.valueOf(fsJiNjAN.dUI84));
                    map.put("x-app-rid", fsJiNjAN.uTIfLNK0);
                    map.put("retryCount", String.valueOf(Integer.valueOf(fsJiNjAN.rtsRj.getNoOfRetriesDone())));
                    String str = fsJiNjAN.rjljd6i;
                    if (str != null && !StringsKt.isBlank(str)) {
                        map.put("source_vertical_name", fsJiNjAN.rjljd6i.toString());
                    }
                    String str2 = fsJiNjAN.zPJpxWz;
                    if (str2 != null && !StringsKt.isBlank(str2)) {
                        map.put(PBNetworkConstants.MID, fsJiNjAN.zPJpxWz.toString());
                    }
                    String str3 = fsJiNjAN.oZ7qYn;
                    if (str3 != null && !StringsKt.isBlank(str3)) {
                        map.put("subVerticalName", fsJiNjAN.oZ7qYn.toString());
                    }
                    PBNetworkConnectionMatrices pBNetworkConnectionMatrices2 = fsJiNjAN.n84TFkA9;
                    if (pBNetworkConnectionMatrices2 != null) {
                        QChIE25g qChIE25g2 = fsJiNjAN.oyaOvpOs;
                        pBNetworkConnectionMatrices2.setServerResponseTime(HUwff.eszJ2B0a(qChIE25g2 != null ? qChIE25g2.osx7Pl0E : null));
                        QChIE25g qChIE25g3 = fsJiNjAN.oyaOvpOs;
                        if (qChIE25g3 != null) {
                            pBNetworkConnectionMatrices2.setCacheMatrices(new PBNetworkCacheMatrices(qChIE25g3.rjljd6i ? "cache-hit" : "cache-miss", qChIE25g3.zDWsfFRp));
                        }
                    }
                    long j10 = -1;
                    if (fsJiNjAN.c1pvtY) {
                        if (!fsJiNjAN.qLLw0g) {
                            map.put("homeSettled", SDKConstants.FALSE);
                        }
                        if (!PBNetworkModule.isBackgroundLaunch() && (pBNetworkConnectionMatrices = fsJiNjAN.n84TFkA9) != null) {
                            pBNetworkConnectionMatrices.setElapsedTimeFromAppStart(PBNetworkVolley.getTimeDiffFromStart());
                        }
                        QChIE25g qChIE25g4 = fsJiNjAN.oyaOvpOs;
                        if (qChIE25g4 != null) {
                            PBNetworkModuleErrorInterface pBNetworkModuleErrorInterface = fsJiNjAN.aXYSYCVY;
                            Context context = fsJiNjAN.zDWsfFRp;
                            Integer num3 = qChIE25g4.aXYSYCVY;
                            int iIntValue = num3 != null ? num3.intValue() : -1;
                            String str4 = fsJiNjAN.ivfTYNl;
                            String str5 = fsJiNjAN.uYRSwDm;
                            PBNetworkDataModel pBNetworkDataModel = fsJiNjAN.eLbhX59K;
                            if (pBNetworkDataModel != null && (networkResponse = pBNetworkDataModel.getNetworkResponse()) != null) {
                                j10 = networkResponse.networkTimeMs;
                            }
                            PBNetworkResponse networkResponse2 = null;
                            long j11 = j10;
                            PBNetworkDataModel pBNetworkDataModel2 = fsJiNjAN.eLbhX59K;
                            if (pBNetworkDataModel2 != null) {
                                networkResponse2 = pBNetworkDataModel2.getNetworkResponse();
                            }
                            pBNetworkModuleErrorInterface.onApiSuccess(context, iIntValue, str4, str5, j11, networkResponse2, fsJiNjAN.mTWLV, map, fsJiNjAN.yxejkub, fsJiNjAN.n84TFkA9, PBNetworkModule.getNetworkSpeed(), fsJiNjAN.rJCQt16);
                        }
                    } else {
                        long j12 = -1;
                        QChIE25g qChIE25g5 = fsJiNjAN.oyaOvpOs;
                        if (qChIE25g5 != null && (num2 = qChIE25g5.aXYSYCVY) != null && num2.intValue() == -150) {
                            map.put("sslPins", PBNetworkModule.getSSLPinningConfig());
                            PBNetworkModule.updateSSLPinning();
                        }
                        QChIE25g qChIE25g6 = fsJiNjAN.oyaOvpOs;
                        int iIntValue2 = (qChIE25g6 == null || (num = qChIE25g6.aXYSYCVY) == null) ? -1 : num.intValue();
                        PBNetworkCustomError pBNetworkCustomError = fsJiNjAN.eImdmIyv;
                        if (pBNetworkCustomError != null) {
                            PBNetworkModuleErrorInterface errorListner = PBNetworkModule.getErrorListner();
                            Context context2 = fsJiNjAN.zDWsfFRp;
                            String str6 = fsJiNjAN.ivfTYNl;
                            String str7 = fsJiNjAN.uYRSwDm;
                            String message = pBNetworkCustomError.getMessage();
                            QChIE25g qChIE25g7 = fsJiNjAN.oyaOvpOs;
                            if (qChIE25g7 != null) {
                                j12 = qChIE25g7.zDWsfFRp;
                            }
                            errorListner.onApiError(context2, iIntValue2, str6, str7, message, j12, fsJiNjAN.mTWLV, map, fsJiNjAN.yxejkub, fsJiNjAN.n84TFkA9, fsJiNjAN.rJCQt16);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public final PBNetworkCustomError eszJ2B0a(String str, PBNetworkCustomError.ErrorType errorType, Integer num, QChIE25g qChIE25g, boolean z10) {
        boolean z11;
        Context context = this.zDWsfFRp;
        String str2 = this.ivfTYNl;
        if (qChIE25g != null) {
            z11 = qChIE25g.zPJpxWz;
        }
        PBNetworkCustomError pBNetworkCustomErrorEszJ2B0a = VI3TfJlk.eszJ2B0a(context, str2, str, errorType, num, qChIE25g, z10, z11);
        this.eImdmIyv = pBNetworkCustomErrorEszJ2B0a;
        return pBNetworkCustomErrorEszJ2B0a;
    }

    public final void zDWsfFRp(PBNetworkCustomError pBNetworkCustomError) {
        if (!pBNetworkCustomError.isRecoverable() || !this.rtsRj.isRetryAvailable()) {
            throw pBNetworkCustomError;
        }
        this.jAM6dcNA.updateTimeoutsForRetry();
        this.rtsRj.startNetworkCall();
    }

    public final PBNetworkDataModel aXYSYCVY(QChIE25g qChIE25g) throws Exception {
        try {
            Integer num = qChIE25g.aXYSYCVY;
            if (num == null) {
                throw new IllegalArgumentException("Status Code Not Received");
            }
            int iIntValue = num.intValue();
            byte[] bArr = qChIE25g.eLbhX59K;
            if (bArr == null) {
                throw new IllegalArgumentException("Response Data is Null");
            }
            if (iIntValue < 200 || iIntValue > 299) {
                throw new IOException();
            }
            Gson gson = XbU7b.eszJ2B0a;
            ArrayList arrayList = qChIE25g.ivfTYNl;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                PBNetworkHeader pBNetworkHeader = (PBNetworkHeader) obj;
                linkedHashMap.put(pBNetworkHeader.getName(), pBNetworkHeader.getValue());
            }
            HicDZW hicDZWEszJ2B0a = ECK8f.eszJ2B0a(bArr, (String) linkedHashMap.get("Content-Encoding"));
            linkedHashMap.remove("Content-Encoding");
            linkedHashMap.remove("content-encoding");
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList2.add(new PBNetworkHeader((String) entry.getKey(), (String) entry.getValue()));
            }
            Integer num2 = qChIE25g.aXYSYCVY;
            PBNetworkResponse pBNetworkResponse = new PBNetworkResponse(num2 != null ? num2.intValue() : -1, qChIE25g.eLbhX59K, false, qChIE25g.zDWsfFRp, (Map<String, String>) linkedHashMap, (List<PBNetworkHeader>) arrayList2);
            pBNetworkResponse.cacheHit = qChIE25g.rjljd6i;
            PBNetworkDataModel pBNetworkDataModel = this.eLbhX59K;
            if (pBNetworkDataModel != null) {
                pBNetworkDataModel.setNetworkResponse(pBNetworkResponse);
            }
            PBNetworkDataModel pBNetworkDataModel2 = this.eLbhX59K;
            PBNetworkDataModel response = pBNetworkDataModel2 != null ? pBNetworkDataModel2.parseResponse(hicDZWEszJ2B0a.eszJ2B0a, XbU7b.eszJ2B0a) : null;
            this.eLbhX59K = response;
            if (response != null) {
                response.setNetworkResponse(pBNetworkResponse);
            }
            return this.eLbhX59K;
        } catch (IOException e10) {
            Integer num3 = qChIE25g.aXYSYCVY;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                if (qChIE25g.eLbhX59K == null) {
                    zDWsfFRp(eszJ2B0a(e10.getMessage(), PBNetworkCustomError.ErrorType.NetworkError, Integer.valueOf(iIntValue2), qChIE25g, false));
                } else if (iIntValue2 == 401 || iIntValue2 == 403) {
                    zDWsfFRp(eszJ2B0a("auth", PBNetworkCustomError.ErrorType.AuthFailureError, Integer.valueOf(iIntValue2), qChIE25g, !Kuh1mAB7.eLbhX59K(this.q1ORKN)));
                } else if (400 <= iIntValue2 && iIntValue2 < 500) {
                    zDWsfFRp(eszJ2B0a("client", PBNetworkCustomError.ErrorType.ServerError, Integer.valueOf(iIntValue2), qChIE25g, false));
                } else if (500 <= iIntValue2 && iIntValue2 < 600) {
                    zDWsfFRp(eszJ2B0a("server", PBNetworkCustomError.ErrorType.ServerError, Integer.valueOf(iIntValue2), qChIE25g, false));
                } else if (300 > iIntValue2 || iIntValue2 >= 400) {
                    zDWsfFRp(eszJ2B0a(unxpZGuGQEiNMG.hHMTY, PBNetworkCustomError.ErrorType.NetworkError, Integer.valueOf(iIntValue2), qChIE25g, false));
                } else {
                    zDWsfFRp(eszJ2B0a("3xx server", PBNetworkCustomError.ErrorType.ServerError, Integer.valueOf(iIntValue2), qChIE25g, false));
                }
            } else {
                zDWsfFRp(eszJ2B0a("network", PBNetworkCustomError.ErrorType.NoConnectionError, -1, qChIE25g, !Kuh1mAB7.eLbhX59K(this.q1ORKN)));
            }
            return null;
        } catch (OutOfMemoryError unused) {
            zDWsfFRp(eszJ2B0a("Out of Memory", PBNetworkCustomError.ErrorType.ParsingError, -1, qChIE25g, false));
            return null;
        }
    }
}
