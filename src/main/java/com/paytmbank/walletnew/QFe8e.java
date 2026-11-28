package com.paytmbank.walletnew;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QFe8e implements FtzTzIH2 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static QFe8e zDWsfFRp;
    public final FtzTzIH2 aXYSYCVY;
    public final FtzTzIH2 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final QFe8e eszJ2B0a(FtzTzIH2 amRemoteDataSource, FtzTzIH2 amLocalDataSource) {
            QFe8e qFe8e;
            Intrinsics.checkNotNullParameter(amRemoteDataSource, "amRemoteDataSource");
            Intrinsics.checkNotNullParameter(amLocalDataSource, "amLocalDataSource");
            QFe8e qFe8e2 = QFe8e.zDWsfFRp;
            if (qFe8e2 != null) {
                return qFe8e2;
            }
            synchronized (QFe8e.class) {
                qFe8e = QFe8e.zDWsfFRp;
                if (qFe8e == null) {
                    qFe8e = new QFe8e(amRemoteDataSource, amLocalDataSource);
                    QFe8e.zDWsfFRp = qFe8e;
                }
            }
            return qFe8e;
        }

        public MY3jR() {
        }
    }

    public QFe8e(FtzTzIH2 amRemoteDataSource, FtzTzIH2 amLocalDataSource) {
        Intrinsics.checkNotNullParameter(amRemoteDataSource, "amRemoteDataSource");
        Intrinsics.checkNotNullParameter(amLocalDataSource, "amLocalDataSource");
        this.eszJ2B0a = amRemoteDataSource;
        this.aXYSYCVY = amLocalDataSource;
    }

    public static final QFe8e ivfTYNl(FtzTzIH2 ftzTzIH2, FtzTzIH2 ftzTzIH3) {
        return eLbhX59K.eszJ2B0a(ftzTzIH2, ftzTzIH3);
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void aXYSYCVY(String str, String str2, String str3, String requestType, FtzTzIH2.MY3jR callback) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a.aXYSYCVY(str, str2, str3, requestType, callback);
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void eLbhX59K(String subsId, boolean z10, FtzTzIH2.AAnYcst disableSubscription) {
        Intrinsics.checkNotNullParameter(subsId, "subsId");
        Intrinsics.checkNotNullParameter(disableSubscription, "disableSubscription");
        this.eszJ2B0a.eLbhX59K(subsId, z10, disableSubscription);
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void eszJ2B0a(FtzTzIH2.LNd998w subscriptionStatus) {
        Intrinsics.checkNotNullParameter(subscriptionStatus, "subscriptionStatus");
        this.eszJ2B0a.eszJ2B0a(subscriptionStatus);
    }
}
