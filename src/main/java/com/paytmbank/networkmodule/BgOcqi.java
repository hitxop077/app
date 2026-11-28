package com.paytmbank.networkmodule;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.paytm.network.errorlogging.ErrorTracer;
import com.paytmbank.networkmodule.model.PBNetworkCacheMatrices;
import com.paytmbank.networkmodule.model.PBNetworkConnectionMatrices;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkCustomVolleyError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkConstants;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class BgOcqi implements Response.Listener, Response.ErrorListener {
    public final /* synthetic */ PBCommonNetworkCall njNibPNp;

    public BgOcqi(PBCommonNetworkCall pBCommonNetworkCall) {
        this.njNibPNp = pBCommonNetworkCall;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02e4 A[Catch: Exception -> 0x0284, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0284, blocks: (B:82:0x023d, B:86:0x0277, B:85:0x0268, B:95:0x0291, B:99:0x02c3, B:98:0x02b6, B:103:0x02e4), top: B:116:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:108:0x030a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0143  */
    /* JADX WARN: Code duplicated, block: B:39:0x0193 A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0196 A[Catch: Exception -> 0x0288, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0288, blocks: (B:32:0x0147, B:37:0x018a, B:52:0x01aa, B:58:0x01b6, B:62:0x01c5, B:65:0x01fc, B:72:0x0218, B:74:0x021d, B:76:0x0223, B:78:0x022d, B:101:0x02df, B:68:0x020d, B:41:0x0196, B:45:0x019d, B:49:0x01a4, B:31:0x0144), top: B:115:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x019a A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x019d A[Catch: Exception -> 0x0288, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0288, blocks: (B:32:0x0147, B:37:0x018a, B:52:0x01aa, B:58:0x01b6, B:62:0x01c5, B:65:0x01fc, B:72:0x0218, B:74:0x021d, B:76:0x0223, B:78:0x022d, B:101:0x02df, B:68:0x020d, B:41:0x0196, B:45:0x019d, B:49:0x01a4, B:31:0x0144), top: B:115:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01a1 A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01a4 A[Catch: Exception -> 0x0288, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0288, blocks: (B:32:0x0147, B:37:0x018a, B:52:0x01aa, B:58:0x01b6, B:62:0x01c5, B:65:0x01fc, B:72:0x0218, B:74:0x021d, B:76:0x0223, B:78:0x022d, B:101:0x02df, B:68:0x020d, B:41:0x0196, B:45:0x019d, B:49:0x01a4, B:31:0x0144), top: B:115:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a8 A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01b0 A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c0 A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d1 A[Catch: Exception -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:24:0x011e, B:26:0x0124, B:34:0x0179, B:36:0x017f, B:39:0x0193, B:55:0x01b0, B:60:0x01c0, B:64:0x01d1, B:43:0x019a, B:47:0x01a1, B:51:0x01a8), top: B:111:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x020b  */
    /* JADX WARN: Code duplicated, block: B:68:0x020d A[Catch: Exception -> 0x0288, TryCatch #2 {Exception -> 0x0288, blocks: (B:32:0x0147, B:37:0x018a, B:52:0x01aa, B:58:0x01b6, B:62:0x01c5, B:65:0x01fc, B:72:0x0218, B:74:0x021d, B:76:0x0223, B:78:0x022d, B:101:0x02df, B:68:0x020d, B:41:0x0196, B:45:0x019d, B:49:0x01a4, B:31:0x0144), top: B:115:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0215  */
    /* JADX WARN: Code duplicated, block: B:71:0x0217  */
    /* JADX WARN: Code duplicated, block: B:74:0x021d A[Catch: Exception -> 0x0288, TryCatch #2 {Exception -> 0x0288, blocks: (B:32:0x0147, B:37:0x018a, B:52:0x01aa, B:58:0x01b6, B:62:0x01c5, B:65:0x01fc, B:72:0x0218, B:74:0x021d, B:76:0x0223, B:78:0x022d, B:101:0x02df, B:68:0x020d, B:41:0x0196, B:45:0x019d, B:49:0x01a4, B:31:0x0144), top: B:115:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0223 A[Catch: Exception -> 0x0288, TryCatch #2 {Exception -> 0x0288, blocks: (B:32:0x0147, B:37:0x018a, B:52:0x01aa, B:58:0x01b6, B:62:0x01c5, B:65:0x01fc, B:72:0x0218, B:74:0x021d, B:76:0x0223, B:78:0x022d, B:101:0x02df, B:68:0x020d, B:41:0x0196, B:45:0x019d, B:49:0x01a4, B:31:0x0144), top: B:115:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x028c  */
    /* JADX WARN: Code duplicated, block: B:93:0x028e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0291 A[Catch: Exception -> 0x0284, TryCatch #3 {Exception -> 0x0284, blocks: (B:82:0x023d, B:86:0x0277, B:85:0x0268, B:95:0x0291, B:99:0x02c3, B:98:0x02b6, B:103:0x02e4), top: B:116:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b6 A[Catch: Exception -> 0x0284, TryCatch #3 {Exception -> 0x0284, blocks: (B:82:0x023d, B:86:0x0277, B:85:0x0268, B:95:0x0291, B:99:0x02c3, B:98:0x02b6, B:103:0x02e4), top: B:116:0x021b }] */
    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        int i10;
        String str;
        String message;
        String str2;
        char c10;
        int i11;
        PBCommonNetworkCall pBCommonNetworkCall;
        PBCommonNetworkCall pBCommonNetworkCall2;
        Objects.toString(this.njNibPNp.mRequest);
        Objects.toString(volleyError);
        PBCommonNetworkRequest pBCommonNetworkRequest = this.njNibPNp.mRequest;
        if (pBCommonNetworkRequest == null || !pBCommonNetworkRequest.isCanceled()) {
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError(volleyError.getMessage());
            PBNetworkCustomError.ErrorType errorType = PBNetworkCustomError.ErrorType.NetworkError;
            int i12 = -1;
            try {
                String string = this.njNibPNp.mContext.getResources().getString(IMpOqqn.error_dialog_title);
                String string2 = this.njNibPNp.mContext.getResources().getString(IMpOqqn.error_dialog_body);
                pBNetworkCustomError.setUrl(this.njNibPNp.mUrl);
                pBNetworkCustomError.setmAlertTitle(string2);
                pBNetworkCustomError.setAlertMessage(string);
                NetworkResponse networkResponse = volleyError.networkResponse;
                if (volleyError instanceof PBNetworkCustomVolleyError) {
                    networkResponse = ((PBNetworkCustomVolleyError) volleyError).networkResponse;
                    errorType = ((PBNetworkCustomVolleyError) volleyError).getErrorType();
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("network_library_name", "OkHttp");
                map.put("decompressionTime", String.valueOf(this.njNibPNp.mRequest.getDecompressionTime()));
                map.put("decompressedSize", String.valueOf(this.njNibPNp.mRequest.getDecompressedSize()));
                map.put("screen_name", this.njNibPNp.mScreenName);
                map.put("protocol", this.njNibPNp.mRequest.getProtocol());
                if (!TextUtils.isEmpty(this.njNibPNp.mSubVertical)) {
                    map.put("subVerticalName", this.njNibPNp.mSubVertical);
                }
                if (networkResponse != null) {
                    i12 = networkResponse.statusCode;
                    pBNetworkCustomError.setNetworkResponse(PBNetworkModule.getResponse(networkResponse));
                    if (this.njNibPNp.mRequest.getmMatricesEventListener() != null && this.njNibPNp.mRequest.getmMatricesEventListener().aXYSYCVY() != null) {
                        this.njNibPNp.mRequest.getmMatricesEventListener().aXYSYCVY().setServerResponseTime(this.njNibPNp.getServerResponseTime(pBNetworkCustomError.networkResponse));
                    }
                }
                int i13 = i12;
                if (i13 == 403) {
                    try {
                        if (OhhnIqrf.aXYSYCVY(pBNetworkCustomError)) {
                            map.put("akamai-corelationId", OhhnIqrf.eszJ2B0a(pBNetworkCustomError));
                            map.put("akamai-custom_error_code", String.valueOf(699));
                            pBNetworkCustomError.setAkamaiError(true);
                            OhhnIqrf.eszJ2B0a(pBNetworkCustomError);
                        } else {
                            try {
                                pBNetworkCustomError.setAkamaiError(false);
                            } catch (Exception e10) {
                                e = e10;
                                i12 = i13;
                                e.getMessage();
                                i10 = i12;
                                PBNetworkError pBNetworkErrorAXYSYCVY = VI3TfJlk.aXYSYCVY(this.njNibPNp.mContext, pBNetworkCustomError);
                                pBNetworkCustomError.setmAlertTitle(pBNetworkErrorAXYSYCVY.getTitle());
                                pBNetworkCustomError.setAlertMessage(pBNetworkErrorAXYSYCVY.getMessage());
                                if (pBNetworkCustomError.getErrorType() != null) {
                                    pBNetworkCustomError.getErrorType().name();
                                }
                                Objects.toString(this.njNibPNp.mRequest);
                                PBCommonNetworkCall pBCommonNetworkCall3 = this.njNibPNp;
                                pBCommonNetworkCall3.mApiListener.handleErrorCode(i10, pBCommonNetworkCall3.mResponseModel, pBNetworkCustomError);
                            }
                        }
                        pBNetworkCustomError.setStatusCode(i13);
                        PBCommonNetworkCall pBCommonNetworkCall4 = this.njNibPNp;
                        map.put(pBCommonNetworkCall4.mxappridkey, pBCommonNetworkCall4.mxappridValue);
                        map.put("source_vertical_name", this.njNibPNp.sourceVerticalName);
                        map.put("retryCount", String.valueOf(this.njNibPNp.getNoOfRetriesDone()));
                        str = this.njNibPNp.mid;
                        if (str != null && !str.isEmpty()) {
                            map.put(PBNetworkConstants.MID, this.njNibPNp.mid);
                        }
                        this.njNibPNp.handleSSLPinningErrors(volleyError, map);
                        if (volleyError instanceof AuthFailureError) {
                            errorType = PBNetworkCustomError.ErrorType.AuthFailureError;
                        } else if (volleyError instanceof ServerError) {
                            errorType = PBNetworkCustomError.ErrorType.ServerError;
                        } else if (volleyError instanceof TimeoutError) {
                            errorType = PBNetworkCustomError.ErrorType.TimeOutError;
                        } else if (volleyError instanceof NoConnectionError) {
                            errorType = PBNetworkCustomError.ErrorType.NoConnectionError;
                        }
                        pBNetworkCustomError.setErrorType(errorType);
                        if (errorType != null) {
                            message = errorType.name();
                        } else {
                            message = null;
                        }
                        if (!TextUtils.isEmpty(volleyError.getMessage())) {
                            message = volleyError.getMessage();
                        }
                        str2 = message;
                        if (this.njNibPNp.mRequest.getmMatricesEventListener() != null) {
                            this.njNibPNp.mRequest.getmMatricesEventListener().q1ORKN = volleyError.getNetworkTimeMs();
                            pBNetworkCustomError.setRequestSent(this.njNibPNp.mRequest.getmMatricesEventListener().eImdmIyv);
                            boolean z10 = this.njNibPNp.mRequest.getmMatricesEventListener().eImdmIyv;
                        }
                        if (ErrorTracer.url.equals(this.njNibPNp.mUrl)) {
                            c10 = 3;
                        } else if (str2.contains("Exception")) {
                            c10 = 2;
                        } else {
                            c10 = 1;
                        }
                        volleyError.getNetworkTimeMs();
                        try {
                            if (c10 == 1) {
                                i11 = i13;
                                if (c10 == 2) {
                                    PBCommonNetworkCall pBCommonNetworkCall5 = this.njNibPNp;
                                    Context context = pBCommonNetworkCall5.mContext;
                                    String str3 = pBCommonNetworkCall5.mUrl;
                                    String str4 = pBCommonNetworkCall5.mRequestBody;
                                    long networkTimeMs = volleyError.getNetworkTimeMs();
                                    pBCommonNetworkCall = this.njNibPNp;
                                    PBCommonNetworkCall.UserFacing userFacing = pBCommonNetworkCall.mUserFacing;
                                    String str5 = pBCommonNetworkCall.mVerticalId;
                                    if (pBCommonNetworkCall.mRequest.getmMatricesEventListener() == null) {
                                        this.njNibPNp.mRequest.getmMatricesEventListener().aXYSYCVY();
                                    }
                                    SFMiYa.eszJ2B0a(i11, networkTimeMs, context, userFacing, this.njNibPNp.mRequest.getmMatricesEventListener(), PBNetworkModule.getErrorListner(), str3, str4, str2, str5, map, this.njNibPNp.mRequestHeaders);
                                    i11 = i11;
                                } else {
                                    SFMiYa.eszJ2B0a = str2;
                                }
                            } else if (PBNetworkModule.getErrorListner() != null) {
                                pBCommonNetworkCall2 = this.njNibPNp;
                                if (!(pBCommonNetworkCall2.mRequest instanceof YcaGN) || pBCommonNetworkCall2.mVerticalId.equals(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString())) {
                                    return;
                                }
                                i11 = i13;
                                PBNetworkModuleErrorInterface errorListner = PBNetworkModule.getErrorListner();
                                PBCommonNetworkCall pBCommonNetworkCall6 = this.njNibPNp;
                                Context context2 = pBCommonNetworkCall6.mContext;
                                String str6 = pBCommonNetworkCall6.mUrl;
                                String str7 = pBCommonNetworkCall6.mRequestBody;
                                long networkTimeMs2 = volleyError.getNetworkTimeMs();
                                PBCommonNetworkCall pBCommonNetworkCall7 = this.njNibPNp;
                                errorListner.onApiError(context2, i11, str6, str7, str2, networkTimeMs2, pBCommonNetworkCall7.mUserFacing, map, pBCommonNetworkCall7.mVerticalId, pBCommonNetworkCall7.mRequest.getmMatricesEventListener() != null ? this.njNibPNp.mRequest.getmMatricesEventListener().aXYSYCVY() : null, this.njNibPNp.mRequestHeaders);
                            } else {
                                i11 = i13;
                            }
                            i10 = i11;
                        } catch (Exception e11) {
                            e = e11;
                            i12 = i13;
                            e.getMessage();
                            i10 = i12;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        i12 = i13;
                        e.getMessage();
                        i10 = i12;
                    }
                } else {
                    pBNetworkCustomError.setAkamaiError(false);
                    pBNetworkCustomError.setStatusCode(i13);
                    PBCommonNetworkCall pBCommonNetworkCall8 = this.njNibPNp;
                    map.put(pBCommonNetworkCall8.mxappridkey, pBCommonNetworkCall8.mxappridValue);
                    map.put("source_vertical_name", this.njNibPNp.sourceVerticalName);
                    map.put("retryCount", String.valueOf(this.njNibPNp.getNoOfRetriesDone()));
                    str = this.njNibPNp.mid;
                    if (str != null) {
                        map.put(PBNetworkConstants.MID, this.njNibPNp.mid);
                    }
                    this.njNibPNp.handleSSLPinningErrors(volleyError, map);
                    if (volleyError instanceof AuthFailureError) {
                        errorType = PBNetworkCustomError.ErrorType.AuthFailureError;
                    } else if (volleyError instanceof ServerError) {
                        errorType = PBNetworkCustomError.ErrorType.ServerError;
                    } else if (volleyError instanceof TimeoutError) {
                        errorType = PBNetworkCustomError.ErrorType.TimeOutError;
                    } else if (volleyError instanceof NoConnectionError) {
                        errorType = PBNetworkCustomError.ErrorType.NoConnectionError;
                    }
                    pBNetworkCustomError.setErrorType(errorType);
                    if (errorType != null) {
                        message = errorType.name();
                    } else {
                        message = null;
                    }
                    if (!TextUtils.isEmpty(volleyError.getMessage())) {
                        message = volleyError.getMessage();
                    }
                    str2 = message;
                    if (this.njNibPNp.mRequest.getmMatricesEventListener() != null) {
                        this.njNibPNp.mRequest.getmMatricesEventListener().q1ORKN = volleyError.getNetworkTimeMs();
                        pBNetworkCustomError.setRequestSent(this.njNibPNp.mRequest.getmMatricesEventListener().eImdmIyv);
                        boolean z11 = this.njNibPNp.mRequest.getmMatricesEventListener().eImdmIyv;
                    }
                    if (ErrorTracer.url.equals(this.njNibPNp.mUrl)) {
                        c10 = 3;
                    } else if (str2.contains("Exception")) {
                        c10 = 2;
                    } else {
                        c10 = 1;
                    }
                    volleyError.getNetworkTimeMs();
                    if (c10 == 1) {
                        i11 = i13;
                        if (c10 == 2) {
                            PBCommonNetworkCall pBCommonNetworkCall9 = this.njNibPNp;
                            Context context3 = pBCommonNetworkCall9.mContext;
                            String str8 = pBCommonNetworkCall9.mUrl;
                            String str9 = pBCommonNetworkCall9.mRequestBody;
                            long networkTimeMs3 = volleyError.getNetworkTimeMs();
                            pBCommonNetworkCall = this.njNibPNp;
                            PBCommonNetworkCall.UserFacing userFacing2 = pBCommonNetworkCall.mUserFacing;
                            String str10 = pBCommonNetworkCall.mVerticalId;
                            if (pBCommonNetworkCall.mRequest.getmMatricesEventListener() == null) {
                                this.njNibPNp.mRequest.getmMatricesEventListener().aXYSYCVY();
                            }
                            SFMiYa.eszJ2B0a(i11, networkTimeMs3, context3, userFacing2, this.njNibPNp.mRequest.getmMatricesEventListener(), PBNetworkModule.getErrorListner(), str8, str9, str2, str10, map, this.njNibPNp.mRequestHeaders);
                            i11 = i11;
                        } else {
                            SFMiYa.eszJ2B0a = str2;
                        }
                    } else {
                        if (PBNetworkModule.getErrorListner() != null) {
                            pBCommonNetworkCall2 = this.njNibPNp;
                            if (pBCommonNetworkCall2.mRequest instanceof YcaGN) {
                                return;
                            } else {
                                return;
                            }
                        }
                        i11 = i13;
                    }
                    i10 = i11;
                }
            } catch (Exception e13) {
                e = e13;
            }
            PBNetworkError pBNetworkErrorAXYSYCVY2 = VI3TfJlk.aXYSYCVY(this.njNibPNp.mContext, pBNetworkCustomError);
            pBNetworkCustomError.setmAlertTitle(pBNetworkErrorAXYSYCVY2.getTitle());
            pBNetworkCustomError.setAlertMessage(pBNetworkErrorAXYSYCVY2.getMessage());
            if (pBNetworkCustomError.getErrorType() != null) {
                pBNetworkCustomError.getErrorType().name();
            }
            Objects.toString(this.njNibPNp.mRequest);
            PBCommonNetworkCall pBCommonNetworkCall10 = this.njNibPNp;
            pBCommonNetworkCall10.mApiListener.handleErrorCode(i10, pBCommonNetworkCall10.mResponseModel, pBNetworkCustomError);
        }
    }

    @Override // com.android.volley.Response.Listener
    public final void onResponse(Object obj) {
        ItX6BnZf itX6BnZf;
        PBNetworkDataModel pBNetworkDataModel = (PBNetworkDataModel) obj;
        Objects.toString(this.njNibPNp.mRequest);
        Objects.toString(pBNetworkDataModel);
        PBNetworkVolley.getTimeDiffFromStart();
        PBCommonNetworkRequest pBCommonNetworkRequest = this.njNibPNp.mRequest;
        if (pBCommonNetworkRequest == null || !pBCommonNetworkRequest.isCanceled()) {
            this.njNibPNp.dispatchSuccessResponse(pBNetworkDataModel);
            PBCommonNetworkCall pBCommonNetworkCall = this.njNibPNp;
            if (pBCommonNetworkCall.mType == PBCommonNetworkCall.MethodType.GET && !pBCommonNetworkCall.shouldSkipCache) {
                pBCommonNetworkCall.updateCache(pBCommonNetworkCall.mUrl, pBNetworkDataModel);
            }
            if (pBNetworkDataModel == null || pBNetworkDataModel.getNetworkResponse() == null) {
                return;
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("network_library_name", "OkHttp");
            map.put("decompressionTime", String.valueOf(this.njNibPNp.mRequest.getDecompressionTime()));
            map.put("decompressedSize", String.valueOf(this.njNibPNp.mRequest.getDecompressedSize()));
            map.put("screen_name", this.njNibPNp.mScreenName);
            map.put("protocol", this.njNibPNp.mRequest.getProtocol());
            String str = this.njNibPNp.mid;
            if (str != null && !str.isEmpty()) {
                map.put(PBNetworkConstants.MID, this.njNibPNp.mid);
            }
            if (!TextUtils.isEmpty(this.njNibPNp.mSubVertical)) {
                map.put("subVerticalName", this.njNibPNp.mSubVertical);
            }
            PBCommonNetworkCall pBCommonNetworkCall2 = this.njNibPNp;
            boolean z10 = false;
            if (!pBCommonNetworkCall2.isBackgroundlaunch && !pBCommonNetworkCall2.homeSettled) {
                map.put("homeSettled", String.valueOf(false));
            }
            PBNetworkResponse networkResponse = pBNetworkDataModel.getNetworkResponse();
            networkResponse.setCacheHit(Boolean.valueOf(this.njNibPNp.mRequest.cacheHit));
            int i10 = pBNetworkDataModel.getNetworkResponse().statusCode;
            PBCommonNetworkCall pBCommonNetworkCall3 = this.njNibPNp;
            map.put(pBCommonNetworkCall3.mxappridkey, pBCommonNetworkCall3.mxappridValue);
            map.put("source_vertical_name", this.njNibPNp.sourceVerticalName);
            map.put("retryCount", String.valueOf(this.njNibPNp.getNoOfRetriesDone()));
            char c10 = ErrorTracer.url.equals(this.njNibPNp.mUrl) ? (char) 3 : (char) 1;
            if (PBNetworkModule.getErrorListner() == null || c10 == 3 || (itX6BnZf = this.njNibPNp.mRequest.getmMatricesEventListener()) == null) {
                return;
            }
            itX6BnZf.q1ORKN = pBNetworkDataModel.getNetworkResponse().networkTimeMs;
            PBNetworkConnectionMatrices pBNetworkConnectionMatricesAXYSYCVY = itX6BnZf.aXYSYCVY();
            pBNetworkConnectionMatricesAXYSYCVY.setServerResponseTime(this.njNibPNp.getServerResponseTime(networkResponse));
            if (!PBNetworkModule.isBackgroundLaunch()) {
                pBNetworkConnectionMatricesAXYSYCVY.setElapsedTimeFromAppStart(PBNetworkVolley.getTimeDiffFromStart());
            }
            PBNetworkCacheMatrices cacheMatrices = pBNetworkConnectionMatricesAXYSYCVY.getCacheMatrices();
            PBCommonNetworkCall pBCommonNetworkCall4 = this.njNibPNp;
            if ((pBCommonNetworkCall4.mRequest instanceof YcaGN) || pBCommonNetworkCall4.mVerticalId.equals(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString())) {
                return;
            }
            if (this.njNibPNp.isNetworkCacheHit && cacheMatrices.isCacheServed()) {
                z10 = true;
            }
            pBNetworkConnectionMatricesAXYSYCVY.setNoNetworkCacheServed(z10);
            PBNetworkModuleErrorInterface errorListner = PBNetworkModule.getErrorListner();
            PBCommonNetworkCall pBCommonNetworkCall5 = this.njNibPNp;
            Context context = pBCommonNetworkCall5.mContext;
            String str2 = pBCommonNetworkCall5.mUrl;
            String str3 = pBCommonNetworkCall5.mRequestBody;
            long cacheServingTime = cacheMatrices.isCacheServed() ? cacheMatrices.getCacheServingTime() : pBNetworkDataModel.getNetworkResponse().networkTimeMs;
            PBCommonNetworkCall pBCommonNetworkCall6 = this.njNibPNp;
            errorListner.onApiSuccess(context, i10, str2, str3, cacheServingTime, networkResponse, pBCommonNetworkCall6.mUserFacing, map, pBCommonNetworkCall6.mVerticalId, pBNetworkConnectionMatricesAXYSYCVY, PBNetworkModule.getNetworkSpeed(), this.njNibPNp.mRequestHeaders);
        }
    }
}
