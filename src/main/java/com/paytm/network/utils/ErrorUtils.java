package com.paytm.network.utils;

import W5.N1vNRFSd;
import android.content.Context;
import android.content.res.Resources;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.Header;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.model.NetworkResponseData;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0007H\u0007J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/paytm/network/utils/ErrorUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "createError", "Lcom/paytm/network/model/NetworkCustomError;", "mContext", "Landroid/content/Context;", "mUrl", "msg", "mErrorType", "Lcom/paytm/network/model/NetworkCustomError$ErrorType;", "httpStatusCode", "", "mResponse", "Lcom/paytm/network/model/NetworkResponseData;", "isErrorRecoverable", "", "requestSent", "createError$networkmodule_release", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/model/NetworkCustomError$ErrorType;Ljava/lang/Integer;Lcom/paytm/network/model/NetworkResponseData;ZZ)Lcom/paytm/network/model/NetworkCustomError;", "getDisplayError", "Lcom/paytm/network/model/CJRError;", "inContext", AddMoneyConstants.THIRD_PARTY_ERROR, "exceptionMessage", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorUtils {
    public static final ErrorUtils INSTANCE = new ErrorUtils();
    private static final String TAG = "ErrorUtils";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkCustomError.ErrorType.values().length];
            try {
                iArr[NetworkCustomError.ErrorType.AuthFailureError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.TimeOutError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.ServerError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.NoConnectionError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.NetworkError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.ParsingError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.ApiCallLimitExceededError.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NetworkCustomError.ErrorType.InvalidArgumentError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ErrorUtils() {
    }

    public static /* synthetic */ NetworkCustomError createError$networkmodule_release$default(ErrorUtils errorUtils, Context context, String str, String str2, NetworkCustomError.ErrorType errorType, Integer num, NetworkResponseData networkResponseData, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            num = null;
        }
        return errorUtils.createError$networkmodule_release(context, str, str2, errorType, num, networkResponseData, (i10 & 64) != 0 ? false : z10, z11);
    }

    @JvmStatic
    public static final CJRError getDisplayError(Context inContext, NetworkCustomError error) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(error, "error");
        CJRError cJRError = new CJRError();
        NetworkCustomError.ErrorType errorType = error.mErrorType;
        switch (errorType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorType.ordinal()]) {
            case 1:
                string = inContext.getString(N1vNRFSd.error_title_auth_failure);
                string2 = inContext.getString(N1vNRFSd.error_msg_auth_failure);
                break;
            case 2:
                string = inContext.getString(N1vNRFSd.network_error_heading);
                string2 = inContext.getString(N1vNRFSd.network_error_message);
                break;
            case 3:
            case 4:
            case 5:
                string = inContext.getString(N1vNRFSd.error_title_inconvenience);
                string2 = inContext.getString(N1vNRFSd.error_msg_default);
                break;
            case 6:
                string = inContext.getString(N1vNRFSd.error_data_display);
                string2 = inContext.getString(N1vNRFSd.parse_error);
                break;
            case 7:
                string = inContext.getString(N1vNRFSd.error_title_api_limit_exceeded);
                string2 = inContext.getString(N1vNRFSd.error_msg_api_limit_exceeded);
                break;
            case 8:
                string = inContext.getString(N1vNRFSd.error_title_invalid_arg);
                string2 = inContext.getString(N1vNRFSd.error_msg_invalid_arg);
                break;
            default:
                string = inContext.getString(N1vNRFSd.error_title_inconvenience);
                string2 = inContext.getString(N1vNRFSd.error_msg_default);
                break;
        }
        int statusCode = error.getStatusCode();
        if (statusCode == 400) {
            string = inContext.getString(N1vNRFSd.error_title_inconvenience);
            string2 = inContext.getString(N1vNRFSd.error_msg_400);
        } else if (statusCode == 404) {
            string = inContext.getString(N1vNRFSd.error_title_inconvenience);
            string2 = inContext.getString(N1vNRFSd.error_msg_404);
        } else if (statusCode == 408) {
            string = inContext.getString(N1vNRFSd.error_title_inconvenience);
            string2 = inContext.getString(N1vNRFSd.error_msg_408);
        } else if (statusCode == 429) {
            string = inContext.getString(N1vNRFSd.error_title_inconvenience);
            string2 = inContext.getString(N1vNRFSd.error_msg_429);
        } else if (statusCode == 500) {
            string = inContext.getString(N1vNRFSd.error_title_inconvenience);
            string2 = inContext.getString(N1vNRFSd.error_msg_500);
        } else if (statusCode == 503) {
            string = inContext.getString(N1vNRFSd.error_title_inconvenience);
            string2 = inContext.getString(N1vNRFSd.error_msg_503);
        }
        cJRError.setTitle(string);
        cJRError.setMessage(string2);
        return cJRError;
    }

    public final NetworkCustomError createError$networkmodule_release(Context mContext, String mUrl, String msg, NetworkCustomError.ErrorType mErrorType, Integer httpStatusCode, NetworkResponseData mResponse, boolean isErrorRecoverable, boolean requestSent) {
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(mErrorType, "mErrorType");
        NetworkCustomError networkCustomError = (msg == null || msg.length() == 0) ? new NetworkCustomError() : new NetworkCustomError(msg);
        networkCustomError.setUrl(mUrl);
        String string = null;
        networkCustomError.setmAlertTitle((mContext == null || (resources2 = mContext.getResources()) == null) ? null : resources2.getString(N1vNRFSd.error_dialog_body));
        if (mContext != null && (resources = mContext.getResources()) != null) {
            string = resources.getString(N1vNRFSd.error_dialog_title);
        }
        networkCustomError.setAlertMessage(string);
        networkCustomError.setErrorType(mErrorType);
        networkCustomError.setRecoverable(isErrorRecoverable);
        networkCustomError.setRequestSent(requestSent);
        if (httpStatusCode != null) {
            networkCustomError.setStatusCode(httpStatusCode.intValue());
            if (mResponse != null) {
                Map<String, String> mapGenerateHeadersListAsKeyValueMap = CronetUtils.INSTANCE.generateHeadersListAsKeyValueMap(mResponse.getAllHeaders());
                if (!mResponse.isEncoded()) {
                    mapGenerateHeadersListAsKeyValueMap.remove("Content-Encoding");
                    mapGenerateHeadersListAsKeyValueMap.remove("content-encoding");
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : mapGenerateHeadersListAsKeyValueMap.entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                networkCustomError.networkResponse = new NetworkResponse(httpStatusCode.intValue(), mResponse.getData(), mResponse.getNotModified(), mResponse.getNetworkTimeMs(), mapGenerateHeadersListAsKeyValueMap, arrayList);
            }
        }
        if (mContext != null) {
            CJRError displayError = getDisplayError(mContext, networkCustomError);
            networkCustomError.setmAlertTitle(displayError.getTitle());
            networkCustomError.setAlertMessage(displayError.getMessage());
        }
        Objects.toString(networkCustomError.getErrorType());
        networkCustomError.getStatusCode();
        Objects.toString(networkCustomError.networkResponse);
        networkCustomError.getMessage();
        return networkCustomError;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JvmStatic
    public static final CJRError getDisplayError(String exceptionMessage, Context inContext) {
        int iIntValue;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        CJRError cJRError = new CJRError();
        if (exceptionMessage != null) {
            int iHashCode = exceptionMessage.hashCode();
            if (iHashCode != -1311914055) {
                if (iHashCode != -617237321) {
                    if (iHashCode != 1700738474) {
                        if (iHashCode == 2038628819 && exceptionMessage.equals("unknown_error")) {
                            string2 = inContext.getString(N1vNRFSd.error_title_inconvenience);
                            string = inContext.getString(N1vNRFSd.error_msg_default);
                        }
                    } else if (exceptionMessage.equals("timeout_error")) {
                        string2 = inContext.getString(N1vNRFSd.network_error_heading);
                        string = inContext.getString(N1vNRFSd.network_error_message);
                    }
                    iIntValue = Integer.valueOf(exceptionMessage).intValue();
                    String string3 = inContext.getString(N1vNRFSd.error_title_inconvenience);
                    if (iIntValue != 400) {
                        string = inContext.getString(N1vNRFSd.error_msg_400);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 404) {
                        string = inContext.getString(N1vNRFSd.error_msg_404);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 408) {
                        string = inContext.getString(N1vNRFSd.error_msg_408);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 429) {
                        string = inContext.getString(N1vNRFSd.error_msg_429);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 500) {
                        string = inContext.getString(N1vNRFSd.error_msg_500);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 503) {
                        string = inContext.getString(N1vNRFSd.error_msg_default);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else {
                        string = inContext.getString(N1vNRFSd.error_msg_503);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    string2 = string3;
                } else if (exceptionMessage.equals("network_error")) {
                    string2 = inContext.getString(N1vNRFSd.network_error_heading);
                    string = inContext.getString(N1vNRFSd.network_error_message);
                } else {
                    iIntValue = Integer.valueOf(exceptionMessage).intValue();
                    String string4 = inContext.getString(N1vNRFSd.error_title_inconvenience);
                    if (iIntValue != 400) {
                        string = inContext.getString(N1vNRFSd.error_msg_400);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 404) {
                        string = inContext.getString(N1vNRFSd.error_msg_404);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 408) {
                        string = inContext.getString(N1vNRFSd.error_msg_408);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 429) {
                        string = inContext.getString(N1vNRFSd.error_msg_429);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 500) {
                        string = inContext.getString(N1vNRFSd.error_msg_500);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else if (iIntValue != 503) {
                        string = inContext.getString(N1vNRFSd.error_msg_default);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else {
                        string = inContext.getString(N1vNRFSd.error_msg_503);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    string2 = string4;
                }
            } else if (exceptionMessage.equals("parsing_error")) {
                string2 = inContext.getString(N1vNRFSd.error_data_display);
                string = inContext.getString(N1vNRFSd.parse_error);
            } else {
                iIntValue = Integer.valueOf(exceptionMessage).intValue();
                String string5 = inContext.getString(N1vNRFSd.error_title_inconvenience);
                if (iIntValue != 400) {
                    string = inContext.getString(N1vNRFSd.error_msg_400);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else if (iIntValue != 404) {
                    string = inContext.getString(N1vNRFSd.error_msg_404);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else if (iIntValue != 408) {
                    string = inContext.getString(N1vNRFSd.error_msg_408);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else if (iIntValue != 429) {
                    string = inContext.getString(N1vNRFSd.error_msg_429);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else if (iIntValue != 500) {
                    string = inContext.getString(N1vNRFSd.error_msg_500);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else if (iIntValue != 503) {
                    string = inContext.getString(N1vNRFSd.error_msg_default);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = inContext.getString(N1vNRFSd.error_msg_503);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                string2 = string5;
            }
        } else {
            try {
                iIntValue = Integer.valueOf(exceptionMessage).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = 0;
            }
            String string6 = inContext.getString(N1vNRFSd.error_title_inconvenience);
            if (iIntValue != 400) {
                string = inContext.getString(N1vNRFSd.error_msg_400);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (iIntValue != 404) {
                string = inContext.getString(N1vNRFSd.error_msg_404);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (iIntValue != 408) {
                string = inContext.getString(N1vNRFSd.error_msg_408);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (iIntValue != 429) {
                string = inContext.getString(N1vNRFSd.error_msg_429);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (iIntValue != 500) {
                string = inContext.getString(N1vNRFSd.error_msg_500);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (iIntValue != 503) {
                string = inContext.getString(N1vNRFSd.error_msg_default);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = inContext.getString(N1vNRFSd.error_msg_503);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            string2 = string6;
        }
        cJRError.setTitle(string2);
        cJRError.setMessage(string);
        return cJRError;
    }
}
