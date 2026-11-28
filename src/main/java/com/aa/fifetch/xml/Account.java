package com.aa.fifetch.xml;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aa/fifetch/xml/Account;", "", "()V", "profile", "Lcom/aa/fifetch/xml/Profile;", "getProfile", "()Lcom/aa/fifetch/xml/Profile;", "setProfile", "(Lcom/aa/fifetch/xml/Profile;)V", "summary", "Lcom/aa/fifetch/xml/Summary;", "getSummary", "()Lcom/aa/fifetch/xml/Summary;", "setSummary", "(Lcom/aa/fifetch/xml/Summary;)V", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Account {
    private Profile profile;
    public Summary summary;

    public final Profile getProfile() {
        return this.profile;
    }

    public final Summary getSummary() {
        Summary summary = this.summary;
        if (summary != null) {
            return summary;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summary");
        return null;
    }

    public final void setProfile(Profile profile) {
        this.profile = profile;
    }

    public final void setSummary(Summary summary) {
        Intrinsics.checkNotNullParameter(summary, "<set-?>");
        this.summary = summary;
    }
}
