package com.paytmbank.walletnew;

import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XDcqeica implements FtzTzIH2 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static XDcqeica eLbhX59K;
    public final RZgNQ eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XDcqeica eszJ2B0a(RZgNQ appExecutors) {
            Intrinsics.checkNotNullParameter(appExecutors, "appExecutors");
            if (XDcqeica.eLbhX59K == null) {
                synchronized (new PropertyReference1Impl() { // from class: com.paytmbank.walletnew.XDcqeica.MY3jR.MY3jR
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return obj.getClass();
                    }
                }) {
                    XDcqeica.eLbhX59K = new XDcqeica(appExecutors, null);
                    Unit unit = Unit.INSTANCE;
                }
            }
            XDcqeica xDcqeica = XDcqeica.eLbhX59K;
            Intrinsics.checkNotNull(xDcqeica);
            return xDcqeica;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ XDcqeica(RZgNQ rZgNQ, DefaultConstructorMarker defaultConstructorMarker) {
        this(rZgNQ);
    }

    public static final XDcqeica ivfTYNl(RZgNQ rZgNQ) {
        return aXYSYCVY.eszJ2B0a(rZgNQ);
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void aXYSYCVY(String str, String str2, String str3, String requestType, FtzTzIH2.MY3jR callback) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void eLbhX59K(String subsId, boolean z10, FtzTzIH2.AAnYcst disableSubscription) {
        Intrinsics.checkNotNullParameter(subsId, "subsId");
        Intrinsics.checkNotNullParameter(disableSubscription, "disableSubscription");
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void eszJ2B0a(FtzTzIH2.LNd998w subscriptionStatus) {
        Intrinsics.checkNotNullParameter(subscriptionStatus, "subscriptionStatus");
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    public XDcqeica(RZgNQ rZgNQ) {
        this.eszJ2B0a = rZgNQ;
    }
}
