package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LazyPaginationBinding;", "", "controller", "Lcom/paytm/sprint/sdk/sdui/engine/ListPaginationController;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "storeAt", "", "itemsPath", "pagination", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ListPaginationController;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;)V", "getController", "()Lcom/paytm/sprint/sdk/sdui/engine/ListPaginationController;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "getStoreAt", "()Ljava/lang/String;", "getItemsPath", "getPagination", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LazyPaginationBinding {
    private final ListPaginationController controller;
    private final String itemsPath;
    private final LayoutComponent.PaginationConfig pagination;
    private final DataProviderSourceConfig source;
    private final String storeAt;

    public LazyPaginationBinding(ListPaginationController controller, DataProviderSourceConfig source, String storeAt, String itemsPath, LayoutComponent.PaginationConfig pagination) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(itemsPath, "itemsPath");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        this.controller = controller;
        this.source = source;
        this.storeAt = storeAt;
        this.itemsPath = itemsPath;
        this.pagination = pagination;
    }

    public final ListPaginationController getController() {
        return this.controller;
    }

    public final String getItemsPath() {
        return this.itemsPath;
    }

    public final LayoutComponent.PaginationConfig getPagination() {
        return this.pagination;
    }

    public final DataProviderSourceConfig getSource() {
        return this.source;
    }

    public final String getStoreAt() {
        return this.storeAt;
    }
}
