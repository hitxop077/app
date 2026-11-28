package com.paytm.sprint.sdk.sdui.render;

import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.sprint.sdk.debug.BindingTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u001c\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u001c()*+,-./0123456789:;<=>?@ABC¨\u0006D"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "", "<init>", "()V", "stableId", "", "getStableId", "()Ljava/lang/String;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "Column", "Row", "Box", "Text", "RichText", "Button", "Card", SFConstants.IMAGE, "Rive", "Lottie", "Spacer", "LazyList", "LazyGrid", "Divider", "Icon", "TextField", "SearchBar", "Checkbox", "SwitchNode", "LinearProgress", "CircularProgress", "Custom", "RefNode", "Dialog", "BottomSheet", "Tabs", "CollapsingLayout", "TopBar", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$BottomSheet;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Box;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Button;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Card;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Checkbox;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$CircularProgress;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$CollapsingLayout;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Column;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Custom;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Dialog;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Divider;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Icon;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Image;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$LazyGrid;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$LazyList;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$LinearProgress;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Lottie;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$RefNode;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$RichText;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Rive;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Row;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$SearchBar;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Spacer;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$SwitchNode;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Tabs;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Text;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$TextField;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$TopBar;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UiRenderNode {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$BottomSheet;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "bottomSheet", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;", "contentIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getBottomSheet", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$BottomSheet;", "getContentIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BottomSheet extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.BottomSheet bottomSheet;
        private final UiRenderNode contentIr;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheet(String stableId, LayoutComponent.BottomSheet bottomSheet, UiRenderNode uiRenderNode) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.stableId = stableId;
            this.bottomSheet = bottomSheet;
            this.contentIr = uiRenderNode;
        }

        public static /* synthetic */ BottomSheet copy$default(BottomSheet bottomSheet, String str, LayoutComponent.BottomSheet bottomSheet2, UiRenderNode uiRenderNode, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bottomSheet.stableId;
            }
            if ((i10 & 2) != 0) {
                bottomSheet2 = bottomSheet.bottomSheet;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = bottomSheet.contentIr;
            }
            return bottomSheet.copy(str, bottomSheet2, uiRenderNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.BottomSheet getBottomSheet() {
            return this.bottomSheet;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        public final BottomSheet copy(String stableId, LayoutComponent.BottomSheet bottomSheet, UiRenderNode contentIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            return new BottomSheet(stableId, bottomSheet, contentIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheet)) {
                return false;
            }
            BottomSheet bottomSheet = (BottomSheet) other;
            return Intrinsics.areEqual(this.stableId, bottomSheet.stableId) && Intrinsics.areEqual(this.bottomSheet, bottomSheet.bottomSheet) && Intrinsics.areEqual(this.contentIr, bottomSheet.contentIr);
        }

        public final LayoutComponent.BottomSheet getBottomSheet() {
            return this.bottomSheet;
        }

        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.bottomSheet;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.bottomSheet.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.contentIr;
            return iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode());
        }

        public String toString() {
            return "BottomSheet(stableId=" + this.stableId + ", bottomSheet=" + this.bottomSheet + ", contentIr=" + this.contentIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Box;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "box", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "childrenIr", "", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;Ljava/util/List;)V", "getStableId", "()Ljava/lang/String;", "getBox", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "getChildrenIr", "()Ljava/util/List;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Box extends UiRenderNode {
        public static final int $stable = 8;
        private final LayoutComponent.Box box;
        private final List<UiRenderNode> childrenIr;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Box(String stableId, LayoutComponent.Box box, List<? extends UiRenderNode> childrenIr) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(box, "box");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            this.stableId = stableId;
            this.box = box;
            this.childrenIr = childrenIr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Box copy$default(Box box, String str, LayoutComponent.Box box2, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = box.stableId;
            }
            if ((i10 & 2) != 0) {
                box2 = box.box;
            }
            if ((i10 & 4) != 0) {
                list = box.childrenIr;
            }
            return box.copy(str, box2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Box getBox() {
            return this.box;
        }

        public final List<UiRenderNode> component3() {
            return this.childrenIr;
        }

        public final Box copy(String stableId, LayoutComponent.Box box, List<? extends UiRenderNode> childrenIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(box, "box");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            return new Box(stableId, box, childrenIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return Intrinsics.areEqual(this.stableId, box.stableId) && Intrinsics.areEqual(this.box, box.box) && Intrinsics.areEqual(this.childrenIr, box.childrenIr);
        }

        public final LayoutComponent.Box getBox() {
            return this.box;
        }

        public final List<UiRenderNode> getChildrenIr() {
            return this.childrenIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.box;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (((this.stableId.hashCode() * 31) + this.box.hashCode()) * 31) + this.childrenIr.hashCode();
        }

        public String toString() {
            return "Box(stableId=" + this.stableId + ", box=" + this.box + ", childrenIr=" + this.childrenIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Button;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "button", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;)V", "getStableId", "()Ljava/lang/String;", "getButton", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Button;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Button extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Button button;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Button(String stableId, LayoutComponent.Button button) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(button, "button");
            this.stableId = stableId;
            this.button = button;
        }

        public static /* synthetic */ Button copy$default(Button button, String str, LayoutComponent.Button button2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = button.stableId;
            }
            if ((i10 & 2) != 0) {
                button2 = button.button;
            }
            return button.copy(str, button2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Button getButton() {
            return this.button;
        }

        public final Button copy(String stableId, LayoutComponent.Button button) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(button, "button");
            return new Button(stableId, button);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.areEqual(this.stableId, button.stableId) && Intrinsics.areEqual(this.button, button.button);
        }

        public final LayoutComponent.Button getButton() {
            return this.button;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.button;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.button.hashCode();
        }

        public String toString() {
            return "Button(stableId=" + this.stableId + ", button=" + this.button + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Card;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", BaseViewModel.PaymentType.CARD, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", "childrenIr", "", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;Ljava/util/List;)V", "getStableId", "()Ljava/lang/String;", "getCard", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Card;", "getChildrenIr", "()Ljava/util/List;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Card extends UiRenderNode {
        public static final int $stable = 8;
        private final LayoutComponent.Card card;
        private final List<UiRenderNode> childrenIr;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Card(String stableId, LayoutComponent.Card card, List<? extends UiRenderNode> childrenIr) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            this.stableId = stableId;
            this.card = card;
            this.childrenIr = childrenIr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Card copy$default(Card card, String str, LayoutComponent.Card card2, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = card.stableId;
            }
            if ((i10 & 2) != 0) {
                card2 = card.card;
            }
            if ((i10 & 4) != 0) {
                list = card.childrenIr;
            }
            return card.copy(str, card2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Card getCard() {
            return this.card;
        }

        public final List<UiRenderNode> component3() {
            return this.childrenIr;
        }

        public final Card copy(String stableId, LayoutComponent.Card card, List<? extends UiRenderNode> childrenIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            return new Card(stableId, card, childrenIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.areEqual(this.stableId, card.stableId) && Intrinsics.areEqual(this.card, card.card) && Intrinsics.areEqual(this.childrenIr, card.childrenIr);
        }

        public final LayoutComponent.Card getCard() {
            return this.card;
        }

        public final List<UiRenderNode> getChildrenIr() {
            return this.childrenIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.card;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (((this.stableId.hashCode() * 31) + this.card.hashCode()) * 31) + this.childrenIr.hashCode();
        }

        public String toString() {
            return "Card(stableId=" + this.stableId + ", card=" + this.card + ", childrenIr=" + this.childrenIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Checkbox;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "checkbox", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;)V", "getStableId", "()Ljava/lang/String;", "getCheckbox", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Checkbox;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Checkbox extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Checkbox checkbox;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Checkbox(String stableId, LayoutComponent.Checkbox checkbox) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(checkbox, "checkbox");
            this.stableId = stableId;
            this.checkbox = checkbox;
        }

        public static /* synthetic */ Checkbox copy$default(Checkbox checkbox, String str, LayoutComponent.Checkbox checkbox2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = checkbox.stableId;
            }
            if ((i10 & 2) != 0) {
                checkbox2 = checkbox.checkbox;
            }
            return checkbox.copy(str, checkbox2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Checkbox getCheckbox() {
            return this.checkbox;
        }

        public final Checkbox copy(String stableId, LayoutComponent.Checkbox checkbox) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(checkbox, "checkbox");
            return new Checkbox(stableId, checkbox);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Checkbox)) {
                return false;
            }
            Checkbox checkbox = (Checkbox) other;
            return Intrinsics.areEqual(this.stableId, checkbox.stableId) && Intrinsics.areEqual(this.checkbox, checkbox.checkbox);
        }

        public final LayoutComponent.Checkbox getCheckbox() {
            return this.checkbox;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.checkbox;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.checkbox.hashCode();
        }

        public String toString() {
            return "Checkbox(stableId=" + this.stableId + ", checkbox=" + this.checkbox + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$CircularProgress;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "circularProgress", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;)V", "getStableId", "()Ljava/lang/String;", "getCircularProgress", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CircularProgress;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CircularProgress extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.CircularProgress circularProgress;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CircularProgress(String stableId, LayoutComponent.CircularProgress circularProgress) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(circularProgress, "circularProgress");
            this.stableId = stableId;
            this.circularProgress = circularProgress;
        }

        public static /* synthetic */ CircularProgress copy$default(CircularProgress circularProgress, String str, LayoutComponent.CircularProgress circularProgress2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = circularProgress.stableId;
            }
            if ((i10 & 2) != 0) {
                circularProgress2 = circularProgress.circularProgress;
            }
            return circularProgress.copy(str, circularProgress2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.CircularProgress getCircularProgress() {
            return this.circularProgress;
        }

        public final CircularProgress copy(String stableId, LayoutComponent.CircularProgress circularProgress) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(circularProgress, "circularProgress");
            return new CircularProgress(stableId, circularProgress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CircularProgress)) {
                return false;
            }
            CircularProgress circularProgress = (CircularProgress) other;
            return Intrinsics.areEqual(this.stableId, circularProgress.stableId) && Intrinsics.areEqual(this.circularProgress, circularProgress.circularProgress);
        }

        public final LayoutComponent.CircularProgress getCircularProgress() {
            return this.circularProgress;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.circularProgress;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.circularProgress.hashCode();
        }

        public String toString() {
            return "CircularProgress(stableId=" + this.stableId + ", circularProgress=" + this.circularProgress + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0001HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$CollapsingLayout;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", BindingTraceBuffer.KIND_COLLAPSING, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "topBarIr", "contentIr", "pinnedSlotIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getCollapsing", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "getTopBarIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "getContentIr", "getPinnedSlotIr", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CollapsingLayout extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.CollapsingLayout collapsing;
        private final UiRenderNode contentIr;
        private final UiRenderNode pinnedSlotIr;
        private final String stableId;
        private final UiRenderNode topBarIr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CollapsingLayout(String stableId, LayoutComponent.CollapsingLayout collapsing, UiRenderNode topBarIr, UiRenderNode contentIr, UiRenderNode uiRenderNode) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(collapsing, "collapsing");
            Intrinsics.checkNotNullParameter(topBarIr, "topBarIr");
            Intrinsics.checkNotNullParameter(contentIr, "contentIr");
            this.stableId = stableId;
            this.collapsing = collapsing;
            this.topBarIr = topBarIr;
            this.contentIr = contentIr;
            this.pinnedSlotIr = uiRenderNode;
        }

        public static /* synthetic */ CollapsingLayout copy$default(CollapsingLayout collapsingLayout, String str, LayoutComponent.CollapsingLayout collapsingLayout2, UiRenderNode uiRenderNode, UiRenderNode uiRenderNode2, UiRenderNode uiRenderNode3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = collapsingLayout.stableId;
            }
            if ((i10 & 2) != 0) {
                collapsingLayout2 = collapsingLayout.collapsing;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = collapsingLayout.topBarIr;
            }
            if ((i10 & 8) != 0) {
                uiRenderNode2 = collapsingLayout.contentIr;
            }
            if ((i10 & 16) != 0) {
                uiRenderNode3 = collapsingLayout.pinnedSlotIr;
            }
            UiRenderNode uiRenderNode4 = uiRenderNode3;
            UiRenderNode uiRenderNode5 = uiRenderNode;
            return collapsingLayout.copy(str, collapsingLayout2, uiRenderNode5, uiRenderNode2, uiRenderNode4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.CollapsingLayout getCollapsing() {
            return this.collapsing;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getTopBarIr() {
            return this.topBarIr;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final UiRenderNode getPinnedSlotIr() {
            return this.pinnedSlotIr;
        }

        public final CollapsingLayout copy(String stableId, LayoutComponent.CollapsingLayout collapsing, UiRenderNode topBarIr, UiRenderNode contentIr, UiRenderNode pinnedSlotIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(collapsing, "collapsing");
            Intrinsics.checkNotNullParameter(topBarIr, "topBarIr");
            Intrinsics.checkNotNullParameter(contentIr, "contentIr");
            return new CollapsingLayout(stableId, collapsing, topBarIr, contentIr, pinnedSlotIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollapsingLayout)) {
                return false;
            }
            CollapsingLayout collapsingLayout = (CollapsingLayout) other;
            return Intrinsics.areEqual(this.stableId, collapsingLayout.stableId) && Intrinsics.areEqual(this.collapsing, collapsingLayout.collapsing) && Intrinsics.areEqual(this.topBarIr, collapsingLayout.topBarIr) && Intrinsics.areEqual(this.contentIr, collapsingLayout.contentIr) && Intrinsics.areEqual(this.pinnedSlotIr, collapsingLayout.pinnedSlotIr);
        }

        public final LayoutComponent.CollapsingLayout getCollapsing() {
            return this.collapsing;
        }

        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        public final UiRenderNode getPinnedSlotIr() {
            return this.pinnedSlotIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.collapsing;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public final UiRenderNode getTopBarIr() {
            return this.topBarIr;
        }

        public int hashCode() {
            int iHashCode = ((((((this.stableId.hashCode() * 31) + this.collapsing.hashCode()) * 31) + this.topBarIr.hashCode()) * 31) + this.contentIr.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.pinnedSlotIr;
            return iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode());
        }

        public String toString() {
            return "CollapsingLayout(stableId=" + this.stableId + ", collapsing=" + this.collapsing + ", topBarIr=" + this.topBarIr + ", contentIr=" + this.contentIr + ", pinnedSlotIr=" + this.pinnedSlotIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Column;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "column", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "childrenIr", "", "childWeights", "", "needsWeightedLayout", "", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;Ljava/util/List;Ljava/util/List;Z)V", "getStableId", "()Ljava/lang/String;", "getColumn", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "getChildrenIr", "()Ljava/util/List;", "getChildWeights", "getNeedsWeightedLayout", "()Z", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Column extends UiRenderNode {
        public static final int $stable = 8;
        private final List<Float> childWeights;
        private final List<UiRenderNode> childrenIr;
        private final LayoutComponent.Column column;
        private final boolean needsWeightedLayout;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Column(String stableId, LayoutComponent.Column column, List<? extends UiRenderNode> childrenIr, List<Float> childWeights, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(column, "column");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            Intrinsics.checkNotNullParameter(childWeights, "childWeights");
            this.stableId = stableId;
            this.column = column;
            this.childrenIr = childrenIr;
            this.childWeights = childWeights;
            this.needsWeightedLayout = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Column copy$default(Column column, String str, LayoutComponent.Column column2, List list, List list2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = column.stableId;
            }
            if ((i10 & 2) != 0) {
                column2 = column.column;
            }
            if ((i10 & 4) != 0) {
                list = column.childrenIr;
            }
            if ((i10 & 8) != 0) {
                list2 = column.childWeights;
            }
            if ((i10 & 16) != 0) {
                z10 = column.needsWeightedLayout;
            }
            boolean z11 = z10;
            List list3 = list;
            return column.copy(str, column2, list3, list2, z11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Column getColumn() {
            return this.column;
        }

        public final List<UiRenderNode> component3() {
            return this.childrenIr;
        }

        public final List<Float> component4() {
            return this.childWeights;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getNeedsWeightedLayout() {
            return this.needsWeightedLayout;
        }

        public final Column copy(String stableId, LayoutComponent.Column column, List<? extends UiRenderNode> childrenIr, List<Float> childWeights, boolean needsWeightedLayout) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(column, "column");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            Intrinsics.checkNotNullParameter(childWeights, "childWeights");
            return new Column(stableId, column, childrenIr, childWeights, needsWeightedLayout);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Column)) {
                return false;
            }
            Column column = (Column) other;
            return Intrinsics.areEqual(this.stableId, column.stableId) && Intrinsics.areEqual(this.column, column.column) && Intrinsics.areEqual(this.childrenIr, column.childrenIr) && Intrinsics.areEqual(this.childWeights, column.childWeights) && this.needsWeightedLayout == column.needsWeightedLayout;
        }

        public final List<Float> getChildWeights() {
            return this.childWeights;
        }

        public final List<UiRenderNode> getChildrenIr() {
            return this.childrenIr;
        }

        public final LayoutComponent.Column getColumn() {
            return this.column;
        }

        public final boolean getNeedsWeightedLayout() {
            return this.needsWeightedLayout;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.column;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (((((((this.stableId.hashCode() * 31) + this.column.hashCode()) * 31) + this.childrenIr.hashCode()) * 31) + this.childWeights.hashCode()) * 31) + Boolean.hashCode(this.needsWeightedLayout);
        }

        public String toString() {
            return "Column(stableId=" + this.stableId + ", column=" + this.column + ", childrenIr=" + this.childrenIr + ", childWeights=" + this.childWeights + ", needsWeightedLayout=" + this.needsWeightedLayout + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Custom;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "custom", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;)V", "getStableId", "()Ljava/lang/String;", "getCustom", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Custom extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Custom custom;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(String stableId, LayoutComponent.Custom custom) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(custom, "custom");
            this.stableId = stableId;
            this.custom = custom;
        }

        public static /* synthetic */ Custom copy$default(Custom custom, String str, LayoutComponent.Custom custom2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = custom.stableId;
            }
            if ((i10 & 2) != 0) {
                custom2 = custom.custom;
            }
            return custom.copy(str, custom2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Custom getCustom() {
            return this.custom;
        }

        public final Custom copy(String stableId, LayoutComponent.Custom custom) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(custom, "custom");
            return new Custom(stableId, custom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custom)) {
                return false;
            }
            Custom custom = (Custom) other;
            return Intrinsics.areEqual(this.stableId, custom.stableId) && Intrinsics.areEqual(this.custom, custom.custom);
        }

        public final LayoutComponent.Custom getCustom() {
            return this.custom;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.custom;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.custom.hashCode();
        }

        public String toString() {
            return "Custom(stableId=" + this.stableId + ", custom=" + this.custom + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Dialog;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "dialog", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;", "contentIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getDialog", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Dialog;", "getContentIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Dialog extends UiRenderNode {
        public static final int $stable = 0;
        private final UiRenderNode contentIr;
        private final LayoutComponent.Dialog dialog;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dialog(String stableId, LayoutComponent.Dialog dialog, UiRenderNode uiRenderNode) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.stableId = stableId;
            this.dialog = dialog;
            this.contentIr = uiRenderNode;
        }

        public static /* synthetic */ Dialog copy$default(Dialog dialog, String str, LayoutComponent.Dialog dialog2, UiRenderNode uiRenderNode, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dialog.stableId;
            }
            if ((i10 & 2) != 0) {
                dialog2 = dialog.dialog;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = dialog.contentIr;
            }
            return dialog.copy(str, dialog2, uiRenderNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Dialog getDialog() {
            return this.dialog;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        public final Dialog copy(String stableId, LayoutComponent.Dialog dialog, UiRenderNode contentIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            return new Dialog(stableId, dialog, contentIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.areEqual(this.stableId, dialog.stableId) && Intrinsics.areEqual(this.dialog, dialog.dialog) && Intrinsics.areEqual(this.contentIr, dialog.contentIr);
        }

        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        public final LayoutComponent.Dialog getDialog() {
            return this.dialog;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.dialog;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.dialog.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.contentIr;
            return iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode());
        }

        public String toString() {
            return "Dialog(stableId=" + this.stableId + ", dialog=" + this.dialog + ", contentIr=" + this.contentIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Divider;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "divider", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;)V", "getStableId", "()Ljava/lang/String;", "getDivider", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Divider;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Divider extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Divider divider;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Divider(String stableId, LayoutComponent.Divider divider) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(divider, "divider");
            this.stableId = stableId;
            this.divider = divider;
        }

        public static /* synthetic */ Divider copy$default(Divider divider, String str, LayoutComponent.Divider divider2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = divider.stableId;
            }
            if ((i10 & 2) != 0) {
                divider2 = divider.divider;
            }
            return divider.copy(str, divider2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Divider getDivider() {
            return this.divider;
        }

        public final Divider copy(String stableId, LayoutComponent.Divider divider) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(divider, "divider");
            return new Divider(stableId, divider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Divider)) {
                return false;
            }
            Divider divider = (Divider) other;
            return Intrinsics.areEqual(this.stableId, divider.stableId) && Intrinsics.areEqual(this.divider, divider.divider);
        }

        public final LayoutComponent.Divider getDivider() {
            return this.divider;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.divider;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.divider.hashCode();
        }

        public String toString() {
            return "Divider(stableId=" + this.stableId + ", divider=" + this.divider + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Icon;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;)V", "getStableId", "()Ljava/lang/String;", "getIcon", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Icon;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Icon extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Icon icon;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Icon(String stableId, LayoutComponent.Icon icon) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.stableId = stableId;
            this.icon = icon;
        }

        public static /* synthetic */ Icon copy$default(Icon icon, String str, LayoutComponent.Icon icon2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = icon.stableId;
            }
            if ((i10 & 2) != 0) {
                icon2 = icon.icon;
            }
            return icon.copy(str, icon2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Icon getIcon() {
            return this.icon;
        }

        public final Icon copy(String stableId, LayoutComponent.Icon icon) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new Icon(stableId, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.areEqual(this.stableId, icon.stableId) && Intrinsics.areEqual(this.icon, icon.icon);
        }

        public final LayoutComponent.Icon getIcon() {
            return this.icon;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.icon;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.icon.hashCode();
        }

        public String toString() {
            return "Icon(stableId=" + this.stableId + ", icon=" + this.icon + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Image;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "image", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;)V", "getStableId", "()Ljava/lang/String;", "getImage", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Image extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Image image;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(String stableId, LayoutComponent.Image image) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(image, "image");
            this.stableId = stableId;
            this.image = image;
        }

        public static /* synthetic */ Image copy$default(Image image, String str, LayoutComponent.Image image2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = image.stableId;
            }
            if ((i10 & 2) != 0) {
                image2 = image.image;
            }
            return image.copy(str, image2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Image getImage() {
            return this.image;
        }

        public final Image copy(String stableId, LayoutComponent.Image image) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(image, "image");
            return new Image(stableId, image);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.areEqual(this.stableId, image.stableId) && Intrinsics.areEqual(this.image, image.image);
        }

        public final LayoutComponent.Image getImage() {
            return this.image;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.image;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.image.hashCode();
        }

        public String toString() {
            return "Image(stableId=" + this.stableId + ", image=" + this.image + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$LazyGrid;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "lazyGrid", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", "itemTemplateIr", "itemTemplatesIr", "", "emptyViewIr", "loadingViewIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getLazyGrid", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyGrid;", "getItemTemplateIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "getItemTemplatesIr", "()Ljava/util/Map;", "getEmptyViewIr", "getLoadingViewIr", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LazyGrid extends UiRenderNode {
        public static final int $stable = 8;
        private final UiRenderNode emptyViewIr;
        private final UiRenderNode itemTemplateIr;
        private final Map<String, UiRenderNode> itemTemplatesIr;
        private final LayoutComponent.LazyGrid lazyGrid;
        private final UiRenderNode loadingViewIr;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LazyGrid(String stableId, LayoutComponent.LazyGrid lazyGrid, UiRenderNode uiRenderNode, Map<String, ? extends UiRenderNode> itemTemplatesIr, UiRenderNode uiRenderNode2, UiRenderNode uiRenderNode3) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(lazyGrid, "lazyGrid");
            Intrinsics.checkNotNullParameter(itemTemplatesIr, "itemTemplatesIr");
            this.stableId = stableId;
            this.lazyGrid = lazyGrid;
            this.itemTemplateIr = uiRenderNode;
            this.itemTemplatesIr = itemTemplatesIr;
            this.emptyViewIr = uiRenderNode2;
            this.loadingViewIr = uiRenderNode3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LazyGrid copy$default(LazyGrid lazyGrid, String str, LayoutComponent.LazyGrid lazyGrid2, UiRenderNode uiRenderNode, Map map, UiRenderNode uiRenderNode2, UiRenderNode uiRenderNode3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = lazyGrid.stableId;
            }
            if ((i10 & 2) != 0) {
                lazyGrid2 = lazyGrid.lazyGrid;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = lazyGrid.itemTemplateIr;
            }
            if ((i10 & 8) != 0) {
                map = lazyGrid.itemTemplatesIr;
            }
            if ((i10 & 16) != 0) {
                uiRenderNode2 = lazyGrid.emptyViewIr;
            }
            if ((i10 & 32) != 0) {
                uiRenderNode3 = lazyGrid.loadingViewIr;
            }
            UiRenderNode uiRenderNode4 = uiRenderNode2;
            UiRenderNode uiRenderNode5 = uiRenderNode3;
            return lazyGrid.copy(str, lazyGrid2, uiRenderNode, map, uiRenderNode4, uiRenderNode5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.LazyGrid getLazyGrid() {
            return this.lazyGrid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getItemTemplateIr() {
            return this.itemTemplateIr;
        }

        public final Map<String, UiRenderNode> component4() {
            return this.itemTemplatesIr;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final UiRenderNode getEmptyViewIr() {
            return this.emptyViewIr;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final UiRenderNode getLoadingViewIr() {
            return this.loadingViewIr;
        }

        public final LazyGrid copy(String stableId, LayoutComponent.LazyGrid lazyGrid, UiRenderNode itemTemplateIr, Map<String, ? extends UiRenderNode> itemTemplatesIr, UiRenderNode emptyViewIr, UiRenderNode loadingViewIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(lazyGrid, "lazyGrid");
            Intrinsics.checkNotNullParameter(itemTemplatesIr, "itemTemplatesIr");
            return new LazyGrid(stableId, lazyGrid, itemTemplateIr, itemTemplatesIr, emptyViewIr, loadingViewIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LazyGrid)) {
                return false;
            }
            LazyGrid lazyGrid = (LazyGrid) other;
            return Intrinsics.areEqual(this.stableId, lazyGrid.stableId) && Intrinsics.areEqual(this.lazyGrid, lazyGrid.lazyGrid) && Intrinsics.areEqual(this.itemTemplateIr, lazyGrid.itemTemplateIr) && Intrinsics.areEqual(this.itemTemplatesIr, lazyGrid.itemTemplatesIr) && Intrinsics.areEqual(this.emptyViewIr, lazyGrid.emptyViewIr) && Intrinsics.areEqual(this.loadingViewIr, lazyGrid.loadingViewIr);
        }

        public final UiRenderNode getEmptyViewIr() {
            return this.emptyViewIr;
        }

        public final UiRenderNode getItemTemplateIr() {
            return this.itemTemplateIr;
        }

        public final Map<String, UiRenderNode> getItemTemplatesIr() {
            return this.itemTemplatesIr;
        }

        public final LayoutComponent.LazyGrid getLazyGrid() {
            return this.lazyGrid;
        }

        public final UiRenderNode getLoadingViewIr() {
            return this.loadingViewIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.lazyGrid;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.lazyGrid.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.itemTemplateIr;
            int iHashCode2 = (((iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode())) * 31) + this.itemTemplatesIr.hashCode()) * 31;
            UiRenderNode uiRenderNode2 = this.emptyViewIr;
            int iHashCode3 = (iHashCode2 + (uiRenderNode2 == null ? 0 : uiRenderNode2.hashCode())) * 31;
            UiRenderNode uiRenderNode3 = this.loadingViewIr;
            return iHashCode3 + (uiRenderNode3 != null ? uiRenderNode3.hashCode() : 0);
        }

        public String toString() {
            return "LazyGrid(stableId=" + this.stableId + ", lazyGrid=" + this.lazyGrid + ", itemTemplateIr=" + this.itemTemplateIr + ", itemTemplatesIr=" + this.itemTemplatesIr + ", emptyViewIr=" + this.emptyViewIr + ", loadingViewIr=" + this.loadingViewIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0001HÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$LazyList;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "lazyList", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "itemTemplateIr", "itemTemplatesIr", "", "emptyViewIr", "loadingViewIr", "scrollIndicatorContentIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getLazyList", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "getItemTemplateIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "getItemTemplatesIr", "()Ljava/util/Map;", "getEmptyViewIr", "getLoadingViewIr", "getScrollIndicatorContentIr", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LazyList extends UiRenderNode {
        public static final int $stable = 8;
        private final UiRenderNode emptyViewIr;
        private final UiRenderNode itemTemplateIr;
        private final Map<String, UiRenderNode> itemTemplatesIr;
        private final LayoutComponent.LazyList lazyList;
        private final UiRenderNode loadingViewIr;
        private final UiRenderNode scrollIndicatorContentIr;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LazyList(String stableId, LayoutComponent.LazyList lazyList, UiRenderNode uiRenderNode, Map<String, ? extends UiRenderNode> itemTemplatesIr, UiRenderNode uiRenderNode2, UiRenderNode uiRenderNode3, UiRenderNode uiRenderNode4) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(lazyList, "lazyList");
            Intrinsics.checkNotNullParameter(itemTemplatesIr, "itemTemplatesIr");
            this.stableId = stableId;
            this.lazyList = lazyList;
            this.itemTemplateIr = uiRenderNode;
            this.itemTemplatesIr = itemTemplatesIr;
            this.emptyViewIr = uiRenderNode2;
            this.loadingViewIr = uiRenderNode3;
            this.scrollIndicatorContentIr = uiRenderNode4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LazyList copy$default(LazyList lazyList, String str, LayoutComponent.LazyList lazyList2, UiRenderNode uiRenderNode, Map map, UiRenderNode uiRenderNode2, UiRenderNode uiRenderNode3, UiRenderNode uiRenderNode4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = lazyList.stableId;
            }
            if ((i10 & 2) != 0) {
                lazyList2 = lazyList.lazyList;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = lazyList.itemTemplateIr;
            }
            if ((i10 & 8) != 0) {
                map = lazyList.itemTemplatesIr;
            }
            if ((i10 & 16) != 0) {
                uiRenderNode2 = lazyList.emptyViewIr;
            }
            if ((i10 & 32) != 0) {
                uiRenderNode3 = lazyList.loadingViewIr;
            }
            if ((i10 & 64) != 0) {
                uiRenderNode4 = lazyList.scrollIndicatorContentIr;
            }
            UiRenderNode uiRenderNode5 = uiRenderNode3;
            UiRenderNode uiRenderNode6 = uiRenderNode4;
            UiRenderNode uiRenderNode7 = uiRenderNode2;
            UiRenderNode uiRenderNode8 = uiRenderNode;
            return lazyList.copy(str, lazyList2, uiRenderNode8, map, uiRenderNode7, uiRenderNode5, uiRenderNode6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.LazyList getLazyList() {
            return this.lazyList;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getItemTemplateIr() {
            return this.itemTemplateIr;
        }

        public final Map<String, UiRenderNode> component4() {
            return this.itemTemplatesIr;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final UiRenderNode getEmptyViewIr() {
            return this.emptyViewIr;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final UiRenderNode getLoadingViewIr() {
            return this.loadingViewIr;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final UiRenderNode getScrollIndicatorContentIr() {
            return this.scrollIndicatorContentIr;
        }

        public final LazyList copy(String stableId, LayoutComponent.LazyList lazyList, UiRenderNode itemTemplateIr, Map<String, ? extends UiRenderNode> itemTemplatesIr, UiRenderNode emptyViewIr, UiRenderNode loadingViewIr, UiRenderNode scrollIndicatorContentIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(lazyList, "lazyList");
            Intrinsics.checkNotNullParameter(itemTemplatesIr, "itemTemplatesIr");
            return new LazyList(stableId, lazyList, itemTemplateIr, itemTemplatesIr, emptyViewIr, loadingViewIr, scrollIndicatorContentIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LazyList)) {
                return false;
            }
            LazyList lazyList = (LazyList) other;
            return Intrinsics.areEqual(this.stableId, lazyList.stableId) && Intrinsics.areEqual(this.lazyList, lazyList.lazyList) && Intrinsics.areEqual(this.itemTemplateIr, lazyList.itemTemplateIr) && Intrinsics.areEqual(this.itemTemplatesIr, lazyList.itemTemplatesIr) && Intrinsics.areEqual(this.emptyViewIr, lazyList.emptyViewIr) && Intrinsics.areEqual(this.loadingViewIr, lazyList.loadingViewIr) && Intrinsics.areEqual(this.scrollIndicatorContentIr, lazyList.scrollIndicatorContentIr);
        }

        public final UiRenderNode getEmptyViewIr() {
            return this.emptyViewIr;
        }

        public final UiRenderNode getItemTemplateIr() {
            return this.itemTemplateIr;
        }

        public final Map<String, UiRenderNode> getItemTemplatesIr() {
            return this.itemTemplatesIr;
        }

        public final LayoutComponent.LazyList getLazyList() {
            return this.lazyList;
        }

        public final UiRenderNode getLoadingViewIr() {
            return this.loadingViewIr;
        }

        public final UiRenderNode getScrollIndicatorContentIr() {
            return this.scrollIndicatorContentIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.lazyList;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.lazyList.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.itemTemplateIr;
            int iHashCode2 = (((iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode())) * 31) + this.itemTemplatesIr.hashCode()) * 31;
            UiRenderNode uiRenderNode2 = this.emptyViewIr;
            int iHashCode3 = (iHashCode2 + (uiRenderNode2 == null ? 0 : uiRenderNode2.hashCode())) * 31;
            UiRenderNode uiRenderNode3 = this.loadingViewIr;
            int iHashCode4 = (iHashCode3 + (uiRenderNode3 == null ? 0 : uiRenderNode3.hashCode())) * 31;
            UiRenderNode uiRenderNode4 = this.scrollIndicatorContentIr;
            return iHashCode4 + (uiRenderNode4 != null ? uiRenderNode4.hashCode() : 0);
        }

        public String toString() {
            return "LazyList(stableId=" + this.stableId + ", lazyList=" + this.lazyList + ", itemTemplateIr=" + this.itemTemplateIr + ", itemTemplatesIr=" + this.itemTemplatesIr + ", emptyViewIr=" + this.emptyViewIr + ", loadingViewIr=" + this.loadingViewIr + ", scrollIndicatorContentIr=" + this.scrollIndicatorContentIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$LinearProgress;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "linearProgress", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;)V", "getStableId", "()Ljava/lang/String;", "getLinearProgress", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LinearProgress;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LinearProgress extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.LinearProgress linearProgress;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinearProgress(String stableId, LayoutComponent.LinearProgress linearProgress) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(linearProgress, "linearProgress");
            this.stableId = stableId;
            this.linearProgress = linearProgress;
        }

        public static /* synthetic */ LinearProgress copy$default(LinearProgress linearProgress, String str, LayoutComponent.LinearProgress linearProgress2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = linearProgress.stableId;
            }
            if ((i10 & 2) != 0) {
                linearProgress2 = linearProgress.linearProgress;
            }
            return linearProgress.copy(str, linearProgress2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.LinearProgress getLinearProgress() {
            return this.linearProgress;
        }

        public final LinearProgress copy(String stableId, LayoutComponent.LinearProgress linearProgress) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(linearProgress, "linearProgress");
            return new LinearProgress(stableId, linearProgress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinearProgress)) {
                return false;
            }
            LinearProgress linearProgress = (LinearProgress) other;
            return Intrinsics.areEqual(this.stableId, linearProgress.stableId) && Intrinsics.areEqual(this.linearProgress, linearProgress.linearProgress);
        }

        public final LayoutComponent.LinearProgress getLinearProgress() {
            return this.linearProgress;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.linearProgress;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.linearProgress.hashCode();
        }

        public String toString() {
            return "LinearProgress(stableId=" + this.stableId + ", linearProgress=" + this.linearProgress + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Lottie;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "lottie", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;", "fallbackIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getLottie", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Lottie;", "getFallbackIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Lottie extends UiRenderNode {
        public static final int $stable = 0;
        private final UiRenderNode fallbackIr;
        private final LayoutComponent.Lottie lottie;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lottie(String stableId, LayoutComponent.Lottie lottie, UiRenderNode uiRenderNode) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(lottie, "lottie");
            this.stableId = stableId;
            this.lottie = lottie;
            this.fallbackIr = uiRenderNode;
        }

        public static /* synthetic */ Lottie copy$default(Lottie lottie, String str, LayoutComponent.Lottie lottie2, UiRenderNode uiRenderNode, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = lottie.stableId;
            }
            if ((i10 & 2) != 0) {
                lottie2 = lottie.lottie;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = lottie.fallbackIr;
            }
            return lottie.copy(str, lottie2, uiRenderNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Lottie getLottie() {
            return this.lottie;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getFallbackIr() {
            return this.fallbackIr;
        }

        public final Lottie copy(String stableId, LayoutComponent.Lottie lottie, UiRenderNode fallbackIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(lottie, "lottie");
            return new Lottie(stableId, lottie, fallbackIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lottie)) {
                return false;
            }
            Lottie lottie = (Lottie) other;
            return Intrinsics.areEqual(this.stableId, lottie.stableId) && Intrinsics.areEqual(this.lottie, lottie.lottie) && Intrinsics.areEqual(this.fallbackIr, lottie.fallbackIr);
        }

        public final UiRenderNode getFallbackIr() {
            return this.fallbackIr;
        }

        public final LayoutComponent.Lottie getLottie() {
            return this.lottie;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.lottie;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.lottie.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.fallbackIr;
            return iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode());
        }

        public String toString() {
            return "Lottie(stableId=" + this.stableId + ", lottie=" + this.lottie + ", fallbackIr=" + this.fallbackIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$RefNode;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "refNode", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;)V", "getStableId", "()Ljava/lang/String;", "getRefNode", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RefNode extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.RefNode refNode;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RefNode(String stableId, LayoutComponent.RefNode refNode) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(refNode, "refNode");
            this.stableId = stableId;
            this.refNode = refNode;
        }

        public static /* synthetic */ RefNode copy$default(RefNode refNode, String str, LayoutComponent.RefNode refNode2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = refNode.stableId;
            }
            if ((i10 & 2) != 0) {
                refNode2 = refNode.refNode;
            }
            return refNode.copy(str, refNode2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.RefNode getRefNode() {
            return this.refNode;
        }

        public final RefNode copy(String stableId, LayoutComponent.RefNode refNode) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(refNode, "refNode");
            return new RefNode(stableId, refNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefNode)) {
                return false;
            }
            RefNode refNode = (RefNode) other;
            return Intrinsics.areEqual(this.stableId, refNode.stableId) && Intrinsics.areEqual(this.refNode, refNode.refNode);
        }

        public final LayoutComponent.RefNode getRefNode() {
            return this.refNode;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.refNode;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.refNode.hashCode();
        }

        public String toString() {
            return "RefNode(stableId=" + this.stableId + ", refNode=" + this.refNode + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$RichText;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "richText", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;)V", "getStableId", "()Ljava/lang/String;", "getRichText", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RichText;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RichText extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.RichText richText;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RichText(String stableId, LayoutComponent.RichText richText) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(richText, "richText");
            this.stableId = stableId;
            this.richText = richText;
        }

        public static /* synthetic */ RichText copy$default(RichText richText, String str, LayoutComponent.RichText richText2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = richText.stableId;
            }
            if ((i10 & 2) != 0) {
                richText2 = richText.richText;
            }
            return richText.copy(str, richText2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.RichText getRichText() {
            return this.richText;
        }

        public final RichText copy(String stableId, LayoutComponent.RichText richText) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(richText, "richText");
            return new RichText(stableId, richText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RichText)) {
                return false;
            }
            RichText richText = (RichText) other;
            return Intrinsics.areEqual(this.stableId, richText.stableId) && Intrinsics.areEqual(this.richText, richText.richText);
        }

        public final LayoutComponent.RichText getRichText() {
            return this.richText;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.richText;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.richText.hashCode();
        }

        public String toString() {
            return "RichText(stableId=" + this.stableId + ", richText=" + this.richText + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Rive;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "rive", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;", "fallbackIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getRive", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Rive;", "getFallbackIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rive extends UiRenderNode {
        public static final int $stable = 0;
        private final UiRenderNode fallbackIr;
        private final LayoutComponent.Rive rive;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rive(String stableId, LayoutComponent.Rive rive, UiRenderNode uiRenderNode) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(rive, "rive");
            this.stableId = stableId;
            this.rive = rive;
            this.fallbackIr = uiRenderNode;
        }

        public static /* synthetic */ Rive copy$default(Rive rive, String str, LayoutComponent.Rive rive2, UiRenderNode uiRenderNode, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rive.stableId;
            }
            if ((i10 & 2) != 0) {
                rive2 = rive.rive;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = rive.fallbackIr;
            }
            return rive.copy(str, rive2, uiRenderNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Rive getRive() {
            return this.rive;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getFallbackIr() {
            return this.fallbackIr;
        }

        public final Rive copy(String stableId, LayoutComponent.Rive rive, UiRenderNode fallbackIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(rive, "rive");
            return new Rive(stableId, rive, fallbackIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rive)) {
                return false;
            }
            Rive rive = (Rive) other;
            return Intrinsics.areEqual(this.stableId, rive.stableId) && Intrinsics.areEqual(this.rive, rive.rive) && Intrinsics.areEqual(this.fallbackIr, rive.fallbackIr);
        }

        public final UiRenderNode getFallbackIr() {
            return this.fallbackIr;
        }

        public final LayoutComponent.Rive getRive() {
            return this.rive;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.rive;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.rive.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.fallbackIr;
            return iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode());
        }

        public String toString() {
            return "Rive(stableId=" + this.stableId + ", rive=" + this.rive + ", fallbackIr=" + this.fallbackIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Row;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "row", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "childrenIr", "", "childWeights", "", "needsWeightedLayout", "", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;Ljava/util/List;Ljava/util/List;Z)V", "getStableId", "()Ljava/lang/String;", "getRow", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "getChildrenIr", "()Ljava/util/List;", "getChildWeights", "getNeedsWeightedLayout", "()Z", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Row extends UiRenderNode {
        public static final int $stable = 8;
        private final List<Float> childWeights;
        private final List<UiRenderNode> childrenIr;
        private final boolean needsWeightedLayout;
        private final LayoutComponent.Row row;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Row(String stableId, LayoutComponent.Row row, List<? extends UiRenderNode> childrenIr, List<Float> childWeights, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(row, "row");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            Intrinsics.checkNotNullParameter(childWeights, "childWeights");
            this.stableId = stableId;
            this.row = row;
            this.childrenIr = childrenIr;
            this.childWeights = childWeights;
            this.needsWeightedLayout = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Row copy$default(Row row, String str, LayoutComponent.Row row2, List list, List list2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = row.stableId;
            }
            if ((i10 & 2) != 0) {
                row2 = row.row;
            }
            if ((i10 & 4) != 0) {
                list = row.childrenIr;
            }
            if ((i10 & 8) != 0) {
                list2 = row.childWeights;
            }
            if ((i10 & 16) != 0) {
                z10 = row.needsWeightedLayout;
            }
            boolean z11 = z10;
            List list3 = list;
            return row.copy(str, row2, list3, list2, z11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Row getRow() {
            return this.row;
        }

        public final List<UiRenderNode> component3() {
            return this.childrenIr;
        }

        public final List<Float> component4() {
            return this.childWeights;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getNeedsWeightedLayout() {
            return this.needsWeightedLayout;
        }

        public final Row copy(String stableId, LayoutComponent.Row row, List<? extends UiRenderNode> childrenIr, List<Float> childWeights, boolean needsWeightedLayout) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(row, "row");
            Intrinsics.checkNotNullParameter(childrenIr, "childrenIr");
            Intrinsics.checkNotNullParameter(childWeights, "childWeights");
            return new Row(stableId, row, childrenIr, childWeights, needsWeightedLayout);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.stableId, row.stableId) && Intrinsics.areEqual(this.row, row.row) && Intrinsics.areEqual(this.childrenIr, row.childrenIr) && Intrinsics.areEqual(this.childWeights, row.childWeights) && this.needsWeightedLayout == row.needsWeightedLayout;
        }

        public final List<Float> getChildWeights() {
            return this.childWeights;
        }

        public final List<UiRenderNode> getChildrenIr() {
            return this.childrenIr;
        }

        public final boolean getNeedsWeightedLayout() {
            return this.needsWeightedLayout;
        }

        public final LayoutComponent.Row getRow() {
            return this.row;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.row;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (((((((this.stableId.hashCode() * 31) + this.row.hashCode()) * 31) + this.childrenIr.hashCode()) * 31) + this.childWeights.hashCode()) * 31) + Boolean.hashCode(this.needsWeightedLayout);
        }

        public String toString() {
            return "Row(stableId=" + this.stableId + ", row=" + this.row + ", childrenIr=" + this.childrenIr + ", childWeights=" + this.childWeights + ", needsWeightedLayout=" + this.needsWeightedLayout + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$SearchBar;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "searchBar", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;)V", "getStableId", "()Ljava/lang/String;", "getSearchBar", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$SearchBar;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SearchBar extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.SearchBar searchBar;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchBar(String stableId, LayoutComponent.SearchBar searchBar) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(searchBar, "searchBar");
            this.stableId = stableId;
            this.searchBar = searchBar;
        }

        public static /* synthetic */ SearchBar copy$default(SearchBar searchBar, String str, LayoutComponent.SearchBar searchBar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = searchBar.stableId;
            }
            if ((i10 & 2) != 0) {
                searchBar2 = searchBar.searchBar;
            }
            return searchBar.copy(str, searchBar2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.SearchBar getSearchBar() {
            return this.searchBar;
        }

        public final SearchBar copy(String stableId, LayoutComponent.SearchBar searchBar) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(searchBar, "searchBar");
            return new SearchBar(stableId, searchBar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchBar)) {
                return false;
            }
            SearchBar searchBar = (SearchBar) other;
            return Intrinsics.areEqual(this.stableId, searchBar.stableId) && Intrinsics.areEqual(this.searchBar, searchBar.searchBar);
        }

        public final LayoutComponent.SearchBar getSearchBar() {
            return this.searchBar;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.searchBar;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.searchBar.hashCode();
        }

        public String toString() {
            return "SearchBar(stableId=" + this.stableId + ", searchBar=" + this.searchBar + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Spacer;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "spacer", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;)V", "getStableId", "()Ljava/lang/String;", "getSpacer", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Spacer;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Spacer extends UiRenderNode {
        public static final int $stable = 0;
        private final LayoutComponent.Spacer spacer;
        private final String stableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Spacer(String stableId, LayoutComponent.Spacer spacer) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(spacer, "spacer");
            this.stableId = stableId;
            this.spacer = spacer;
        }

        public static /* synthetic */ Spacer copy$default(Spacer spacer, String str, LayoutComponent.Spacer spacer2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = spacer.stableId;
            }
            if ((i10 & 2) != 0) {
                spacer2 = spacer.spacer;
            }
            return spacer.copy(str, spacer2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Spacer getSpacer() {
            return this.spacer;
        }

        public final Spacer copy(String stableId, LayoutComponent.Spacer spacer) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(spacer, "spacer");
            return new Spacer(stableId, spacer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Spacer)) {
                return false;
            }
            Spacer spacer = (Spacer) other;
            return Intrinsics.areEqual(this.stableId, spacer.stableId) && Intrinsics.areEqual(this.spacer, spacer.spacer);
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.spacer;
        }

        public final LayoutComponent.Spacer getSpacer() {
            return this.spacer;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.spacer.hashCode();
        }

        public String toString() {
            return "Spacer(stableId=" + this.stableId + ", spacer=" + this.spacer + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$SwitchNode;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", SFMenuAdapter.ITEM_TYPE_TOGGLE_STRING, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;)V", "getStableId", "()Ljava/lang/String;", "getToggle", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Switch;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SwitchNode extends UiRenderNode {
        public static final int $stable = 0;
        private final String stableId;
        private final LayoutComponent.Switch toggle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SwitchNode(String stableId, LayoutComponent.Switch toggle) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            this.stableId = stableId;
            this.toggle = toggle;
        }

        public static /* synthetic */ SwitchNode copy$default(SwitchNode switchNode, String str, LayoutComponent.Switch r10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = switchNode.stableId;
            }
            if ((i10 & 2) != 0) {
                r10 = switchNode.toggle;
            }
            return switchNode.copy(str, r10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Switch getToggle() {
            return this.toggle;
        }

        public final SwitchNode copy(String stableId, LayoutComponent.Switch toggle) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            return new SwitchNode(stableId, toggle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SwitchNode)) {
                return false;
            }
            SwitchNode switchNode = (SwitchNode) other;
            return Intrinsics.areEqual(this.stableId, switchNode.stableId) && Intrinsics.areEqual(this.toggle, switchNode.toggle);
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.toggle;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public final LayoutComponent.Switch getToggle() {
            return this.toggle;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.toggle.hashCode();
        }

        public String toString() {
            return "SwitchNode(stableId=" + this.stableId + ", toggle=" + this.toggle + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Tabs;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "tabs", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;", "contentIr", "", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;Ljava/util/List;)V", "getStableId", "()Ljava/lang/String;", "getTabs", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Tabs;", "getContentIr", "()Ljava/util/List;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tabs extends UiRenderNode {
        public static final int $stable = 8;
        private final List<UiRenderNode> contentIr;
        private final String stableId;
        private final LayoutComponent.Tabs tabs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Tabs(String stableId, LayoutComponent.Tabs tabs, List<? extends UiRenderNode> contentIr) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            Intrinsics.checkNotNullParameter(contentIr, "contentIr");
            this.stableId = stableId;
            this.tabs = tabs;
            this.contentIr = contentIr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Tabs copy$default(Tabs tabs, String str, LayoutComponent.Tabs tabs2, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = tabs.stableId;
            }
            if ((i10 & 2) != 0) {
                tabs2 = tabs.tabs;
            }
            if ((i10 & 4) != 0) {
                list = tabs.contentIr;
            }
            return tabs.copy(str, tabs2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Tabs getTabs() {
            return this.tabs;
        }

        public final List<UiRenderNode> component3() {
            return this.contentIr;
        }

        public final Tabs copy(String stableId, LayoutComponent.Tabs tabs, List<? extends UiRenderNode> contentIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            Intrinsics.checkNotNullParameter(contentIr, "contentIr");
            return new Tabs(stableId, tabs, contentIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tabs)) {
                return false;
            }
            Tabs tabs = (Tabs) other;
            return Intrinsics.areEqual(this.stableId, tabs.stableId) && Intrinsics.areEqual(this.tabs, tabs.tabs) && Intrinsics.areEqual(this.contentIr, tabs.contentIr);
        }

        public final List<UiRenderNode> getContentIr() {
            return this.contentIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.tabs;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public final LayoutComponent.Tabs getTabs() {
            return this.tabs;
        }

        public int hashCode() {
            return (((this.stableId.hashCode() * 31) + this.tabs.hashCode()) * 31) + this.contentIr.hashCode();
        }

        public String toString() {
            return "Tabs(stableId=" + this.stableId + ", tabs=" + this.tabs + ", contentIr=" + this.contentIr + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$Text;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "text", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;)V", "getStableId", "()Ljava/lang/String;", "getText", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text extends UiRenderNode {
        public static final int $stable = 0;
        private final String stableId;
        private final LayoutComponent.Text text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String stableId, LayoutComponent.Text text) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.stableId = stableId;
            this.text = text;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, LayoutComponent.Text text2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = text.stableId;
            }
            if ((i10 & 2) != 0) {
                text2 = text.text;
            }
            return text.copy(str, text2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.Text getText() {
            return this.text;
        }

        public final Text copy(String stableId, LayoutComponent.Text text) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(stableId, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.stableId, text.stableId) && Intrinsics.areEqual(this.text, text.text);
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.text;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public final LayoutComponent.Text getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Text(stableId=" + this.stableId + ", text=" + this.text + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$TextField;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "textField", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;)V", "getStableId", "()Ljava/lang/String;", "getTextField", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TextField;", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TextField extends UiRenderNode {
        public static final int $stable = 0;
        private final String stableId;
        private final LayoutComponent.TextField textField;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextField(String stableId, LayoutComponent.TextField textField) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(textField, "textField");
            this.stableId = stableId;
            this.textField = textField;
        }

        public static /* synthetic */ TextField copy$default(TextField textField, String str, LayoutComponent.TextField textField2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = textField.stableId;
            }
            if ((i10 & 2) != 0) {
                textField2 = textField.textField;
            }
            return textField.copy(str, textField2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.TextField getTextField() {
            return this.textField;
        }

        public final TextField copy(String stableId, LayoutComponent.TextField textField) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(textField, "textField");
            return new TextField(stableId, textField);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextField)) {
                return false;
            }
            TextField textField = (TextField) other;
            return Intrinsics.areEqual(this.stableId, textField.stableId) && Intrinsics.areEqual(this.textField, textField.textField);
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.textField;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public final LayoutComponent.TextField getTextField() {
            return this.textField;
        }

        public int hashCode() {
            return (this.stableId.hashCode() * 31) + this.textField.hashCode();
        }

        public String toString() {
            return "TextField(stableId=" + this.stableId + ", textField=" + this.textField + fsCaRAQgJwKsm.MTmgywLWCY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0001HÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode$TopBar;", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "stableId", "", "topBar", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "navigationIconIr", "toolbarActionsIr", "", "contentIr", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;)V", "getStableId", "()Ljava/lang/String;", "getTopBar", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "getNavigationIconIr", "()Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "getToolbarActionsIr", "()Ljava/util/List;", "getContentIr", "source", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getSource", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TopBar extends UiRenderNode {
        public static final int $stable = 8;
        private final UiRenderNode contentIr;
        private final UiRenderNode navigationIconIr;
        private final String stableId;
        private final List<UiRenderNode> toolbarActionsIr;
        private final LayoutComponent.TopBar topBar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TopBar(String stableId, LayoutComponent.TopBar topBar, UiRenderNode uiRenderNode, List<? extends UiRenderNode> toolbarActionsIr, UiRenderNode contentIr) {
            super(null);
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(topBar, "topBar");
            Intrinsics.checkNotNullParameter(toolbarActionsIr, "toolbarActionsIr");
            Intrinsics.checkNotNullParameter(contentIr, "contentIr");
            this.stableId = stableId;
            this.topBar = topBar;
            this.navigationIconIr = uiRenderNode;
            this.toolbarActionsIr = toolbarActionsIr;
            this.contentIr = contentIr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TopBar copy$default(TopBar topBar, String str, LayoutComponent.TopBar topBar2, UiRenderNode uiRenderNode, List list, UiRenderNode uiRenderNode2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = topBar.stableId;
            }
            if ((i10 & 2) != 0) {
                topBar2 = topBar.topBar;
            }
            if ((i10 & 4) != 0) {
                uiRenderNode = topBar.navigationIconIr;
            }
            if ((i10 & 8) != 0) {
                list = topBar.toolbarActionsIr;
            }
            if ((i10 & 16) != 0) {
                uiRenderNode2 = topBar.contentIr;
            }
            UiRenderNode uiRenderNode3 = uiRenderNode2;
            UiRenderNode uiRenderNode4 = uiRenderNode;
            return topBar.copy(str, topBar2, uiRenderNode4, list, uiRenderNode3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStableId() {
            return this.stableId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent.TopBar getTopBar() {
            return this.topBar;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UiRenderNode getNavigationIconIr() {
            return this.navigationIconIr;
        }

        public final List<UiRenderNode> component4() {
            return this.toolbarActionsIr;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        public final TopBar copy(String stableId, LayoutComponent.TopBar topBar, UiRenderNode navigationIconIr, List<? extends UiRenderNode> toolbarActionsIr, UiRenderNode contentIr) {
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            Intrinsics.checkNotNullParameter(topBar, "topBar");
            Intrinsics.checkNotNullParameter(toolbarActionsIr, "toolbarActionsIr");
            Intrinsics.checkNotNullParameter(contentIr, "contentIr");
            return new TopBar(stableId, topBar, navigationIconIr, toolbarActionsIr, contentIr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopBar)) {
                return false;
            }
            TopBar topBar = (TopBar) other;
            return Intrinsics.areEqual(this.stableId, topBar.stableId) && Intrinsics.areEqual(this.topBar, topBar.topBar) && Intrinsics.areEqual(this.navigationIconIr, topBar.navigationIconIr) && Intrinsics.areEqual(this.toolbarActionsIr, topBar.toolbarActionsIr) && Intrinsics.areEqual(this.contentIr, topBar.contentIr);
        }

        public final UiRenderNode getContentIr() {
            return this.contentIr;
        }

        public final UiRenderNode getNavigationIconIr() {
            return this.navigationIconIr;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public LayoutComponent getSource() {
            return this.topBar;
        }

        @Override // com.paytm.sprint.sdk.sdui.render.UiRenderNode
        public String getStableId() {
            return this.stableId;
        }

        public final List<UiRenderNode> getToolbarActionsIr() {
            return this.toolbarActionsIr;
        }

        public final LayoutComponent.TopBar getTopBar() {
            return this.topBar;
        }

        public int hashCode() {
            int iHashCode = ((this.stableId.hashCode() * 31) + this.topBar.hashCode()) * 31;
            UiRenderNode uiRenderNode = this.navigationIconIr;
            return ((((iHashCode + (uiRenderNode == null ? 0 : uiRenderNode.hashCode())) * 31) + this.toolbarActionsIr.hashCode()) * 31) + this.contentIr.hashCode();
        }

        public String toString() {
            return "TopBar(stableId=" + this.stableId + ", topBar=" + this.topBar + ", navigationIconIr=" + this.navigationIconIr + ", toolbarActionsIr=" + this.toolbarActionsIr + ", contentIr=" + this.contentIr + ")";
        }
    }

    public /* synthetic */ UiRenderNode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract LayoutComponent getSource();

    public abstract String getStableId();

    private UiRenderNode() {
    }
}
