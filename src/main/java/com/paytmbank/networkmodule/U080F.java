package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class U080F {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[PBNetworkCustomError.ErrorType.values().length];
        try {
            iArr[PBNetworkCustomError.ErrorType.AuthFailureError.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.TimeOutError.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.ServerError.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.NoConnectionError.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.NetworkError.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.ParsingError.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.ApiCallLimitExceededError.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[PBNetworkCustomError.ErrorType.InvalidArgumentError.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        eszJ2B0a = iArr;
    }
}
