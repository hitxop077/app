package net.one97.storefront.widgets.component.apprating.bottomsheet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/IssueL2Adapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/widgets/component/apprating/bottomsheet/IssueL2Adapter$ViewHolder;", "", "", "list", "selectedList", "Lnet/one97/storefront/widgets/component/apprating/bottomsheet/CategorySelectedListener;", "listener", "<init>", "(Ljava/util/List;Ljava/util/List;Lnet/one97/storefront/widgets/component/apprating/bottomsheet/CategorySelectedListener;)V", "Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/TextView;", "textView", "label", "", "checked", "", "bindCheckBoxAccessibility", "(Landroid/widget/CheckBox;Landroid/widget/TextView;Ljava/lang/String;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/widgets/component/apprating/bottomsheet/IssueL2Adapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lnet/one97/storefront/widgets/component/apprating/bottomsheet/IssueL2Adapter$ViewHolder;I)V", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getSelectedList", "setSelectedList", "Lnet/one97/storefront/widgets/component/apprating/bottomsheet/CategorySelectedListener;", "getListener", "()Lnet/one97/storefront/widgets/component/apprating/bottomsheet/CategorySelectedListener;", "setListener", "(Lnet/one97/storefront/widgets/component/apprating/bottomsheet/CategorySelectedListener;)V", "ViewHolder", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IssueL2Adapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private List<String> list;
    private CategorySelectedListener listener;
    private List<String> selectedList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/IssueL2Adapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/RadioButton;", "radioButton", "Landroid/widget/RadioButton;", "getRadioButton", "()Landroid/widget/RadioButton;", "setRadioButton", "(Landroid/widget/RadioButton;)V", "Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/CheckBox;", "getCheckBox", "()Landroid/widget/CheckBox;", "setCheckBox", "(Landroid/widget/CheckBox;)V", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "setTextView", "(Landroid/widget/TextView;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private CheckBox checkBox;
        private RadioButton radioButton;
        private TextView textView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            RadioButton radioButton = (RadioButton) itemView.findViewById(R.id.radio_button);
            this.radioButton = radioButton;
            radioButton.setVisibility(8);
            CheckBox checkBox = (CheckBox) itemView.findViewById(R.id.check_box);
            this.checkBox = checkBox;
            checkBox.setVisibility(0);
            this.textView = (TextView) itemView.findViewById(R.id.text);
            this.checkBox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.H8UuVVi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    itemView.performClick();
                }
            });
        }

        public final CheckBox getCheckBox() {
            return this.checkBox;
        }

        public final RadioButton getRadioButton() {
            return this.radioButton;
        }

        public final TextView getTextView() {
            return this.textView;
        }

        public final void setCheckBox(CheckBox checkBox) {
            Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
            this.checkBox = checkBox;
        }

        public final void setRadioButton(RadioButton radioButton) {
            Intrinsics.checkNotNullParameter(radioButton, "<set-?>");
            this.radioButton = radioButton;
        }

        public final void setTextView(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.textView = textView;
        }
    }

    public IssueL2Adapter(List<String> list, List<String> selectedList, CategorySelectedListener categorySelectedListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        this.list = list;
        this.selectedList = selectedList;
        this.listener = categorySelectedListener;
    }

    private final void bindCheckBoxAccessibility(CheckBox checkBox, TextView textView, String label, boolean checked) {
        checkBox.setContentDescription(label);
        checkBox.setChecked(checked);
        textView.setImportantForAccessibility(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(IssueL2Adapter issueL2Adapter, String str, ViewHolder viewHolder, View view) {
        if (issueL2Adapter.selectedList.contains(str)) {
            viewHolder.getCheckBox().setChecked(false);
            List<String> list = issueL2Adapter.selectedList;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            ((ArrayList) list).remove(str);
        } else {
            viewHolder.getCheckBox().setChecked(true);
            List<String> list2 = issueL2Adapter.selectedList;
            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            ((ArrayList) list2).add(str);
        }
        CategorySelectedListener categorySelectedListener = issueL2Adapter.listener;
        if (categorySelectedListener != null) {
            categorySelectedListener.notifyOnItemSelection();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.list.size();
    }

    public final List<String> getList() {
        return this.list;
    }

    public final CategorySelectedListener getListener() {
        return this.listener;
    }

    public final List<String> getSelectedList() {
        return this.selectedList;
    }

    public final void setList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setListener(CategorySelectedListener categorySelectedListener) {
        this.listener = categorySelectedListener;
    }

    public final void setSelectedList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(final ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final String str = this.list.get(position);
        holder.getTextView().setText(str);
        bindCheckBoxAccessibility(holder.getCheckBox(), holder.getTextView(), str, this.selectedList.contains(str));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IssueL2Adapter.onBindViewHolder$lambda$0(this.njNibPNp, str, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.rating_questionnaire_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }
}
