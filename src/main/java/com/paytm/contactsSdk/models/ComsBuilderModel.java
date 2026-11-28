package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/models/ComsBuilderModel;", "", Item.KEY_TAG, "", "comsExpression", "Lcom/paytm/contactsSdk/models/ComsExpressionModel;", "(Ljava/lang/String;Lcom/paytm/contactsSdk/models/ComsExpressionModel;)V", "getComsExpression", "()Lcom/paytm/contactsSdk/models/ComsExpressionModel;", "getTag", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ComsBuilderModel {
    private final ComsExpressionModel comsExpression;
    private final String tag;

    public ComsBuilderModel(String tag, ComsExpressionModel comsExpression) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(comsExpression, "comsExpression");
        this.tag = tag;
        this.comsExpression = comsExpression;
    }

    public static /* synthetic */ ComsBuilderModel copy$default(ComsBuilderModel comsBuilderModel, String str, ComsExpressionModel comsExpressionModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = comsBuilderModel.tag;
        }
        if ((i10 & 2) != 0) {
            comsExpressionModel = comsBuilderModel.comsExpression;
        }
        return comsBuilderModel.copy(str, comsExpressionModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ComsExpressionModel getComsExpression() {
        return this.comsExpression;
    }

    public final ComsBuilderModel copy(String tag, ComsExpressionModel comsExpression) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(comsExpression, "comsExpression");
        return new ComsBuilderModel(tag, comsExpression);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComsBuilderModel)) {
            return false;
        }
        ComsBuilderModel comsBuilderModel = (ComsBuilderModel) other;
        return Intrinsics.areEqual(this.tag, comsBuilderModel.tag) && Intrinsics.areEqual(this.comsExpression, comsBuilderModel.comsExpression);
    }

    public final ComsExpressionModel getComsExpression() {
        return this.comsExpression;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return this.comsExpression.hashCode() + (this.tag.hashCode() * 31);
    }

    public String toString() {
        return "ComsBuilderModel(tag=" + this.tag + ", comsExpression=" + this.comsExpression + ")";
    }
}
