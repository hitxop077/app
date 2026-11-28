package com.paytm.contactsSdk.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/paytm/contactsSdk/models/Schema;", "", "contentUri", "", "columns", "", "(Ljava/lang/String;Ljava/util/List;)V", "getColumns", "()Ljava/util/List;", "getContentUri", "()Ljava/lang/String;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Schema {
    private final List<String> columns;
    private final String contentUri;

    public Schema(String contentUri, List<String> columns) {
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        Intrinsics.checkNotNullParameter(columns, "columns");
        this.contentUri = contentUri;
        this.columns = columns;
    }

    public final List<String> getColumns() {
        return this.columns;
    }

    public final String getContentUri() {
        return this.contentUri;
    }
}
