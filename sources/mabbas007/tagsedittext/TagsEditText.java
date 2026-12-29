package mabbas007.tagsedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class TagsEditText extends AutoCompleteTextView {
    private final TextWatcher A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12233f;
    private String g;
    private boolean h;
    private int i;
    private float j;
    private Drawable k;
    private int l;
    private Drawable m;
    private int n;
    private Drawable o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private boolean v;
    private boolean w;
    private List<d> x;
    private List<Tag> y;
    private e z;

    private static final class Tag implements Parcelable {
        public static final Parcelable.Creator<Tag> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12234f;
        private int g;
        private String h;
        private boolean i;

        static class a implements Parcelable.Creator<Tag> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Tag createFromParcel(Parcel parcel) {
                return new Tag(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Tag[] newArray(int i) {
                return new Tag[i];
            }
        }

        /* synthetic */ Tag(a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int e() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int f() {
            return this.f12234f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(int i) {
            this.g = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(int i) {
            this.f12234f = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String g() {
            return this.h;
        }

        public boolean h() {
            return this.i;
        }

        public void k(String str) {
            this.h = str;
        }

        public void l(boolean z) {
            this.i = z;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f12234f);
            parcel.writeInt(this.g);
            parcel.writeString(this.h);
            parcel.writeInt(this.i ? 1 : 0);
        }

        private Tag() {
        }

        protected Tag(Parcel parcel) {
            this.f12234f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readString();
            this.i = parcel.readInt() == 1;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TagsEditText.this.h) {
                TagsEditText.this.q();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                TagsEditText.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                TagsEditText.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            TagsEditText tagsEditText = TagsEditText.this;
            tagsEditText.addTextChangedListener(tagsEditText.A);
            TagsEditText.this.A.afterTextChanged(TagsEditText.this.getText());
        }
    }

    class c extends ClickableSpan {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f12237f;

        c(d dVar) {
            this.f12237f = dVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Editable text = ((EditText) view).getText();
            TagsEditText.this.h = false;
            TagsEditText.this.p(text, this.f12237f, true);
            TagsEditText.this.h = true;
        }
    }

    private static final class d extends ImageSpan {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Tag f12238f;

        public d(Drawable drawable, String str) {
            super(drawable, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(Tag tag) {
            this.f12238f = tag;
        }

        public Tag b() {
            return this.f12238f;
        }
    }

    public interface e {
        void a(Collection<String> collection);

        void b();
    }

    public TagsEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12233f = " ";
        this.g = BuildConfig.FLAVOR;
        this.h = true;
        this.l = 0;
        this.n = 0;
        this.p = 0;
        this.v = false;
        this.w = false;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.A = new a();
        o(attributeSet, 0, 0);
    }

    private void f(SpannableStringBuilder spannableStringBuilder, d dVar) {
        String source = dVar.getSource();
        spannableStringBuilder.append((CharSequence) source).append((CharSequence) this.f12233f);
        int length = spannableStringBuilder.length();
        int length2 = length - (source.length() + 1);
        int i = length - 1;
        spannableStringBuilder.setSpan(dVar, length2, i, 33);
        spannableStringBuilder.setSpan(new c(dVar), length2, i, 33);
    }

    private void g(List<Tag> list) {
        this.h = false;
        getText().clear();
        Iterator<Tag> it = list.iterator();
        while (it.hasNext()) {
            getText().append((CharSequence) it.next().g()).append((CharSequence) this.f12233f);
        }
        String string = getText().toString();
        this.g = string;
        if (!TextUtils.isEmpty(string)) {
            getText().append("\n");
        }
        this.h = true;
    }

    private void h(String str) {
        if (str.length() != 0) {
            r(str);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator<d> it = this.x.iterator();
            while (it.hasNext()) {
                f(spannableStringBuilder, it.next());
            }
            int size = this.y.size();
            for (int size2 = this.x.size(); size2 < size; size2++) {
                Tag tag = this.y.get(size2);
                String strG = tag.g();
                if (tag.h()) {
                    Drawable drawableK = k(l(strG));
                    drawableK.setBounds(0, 0, drawableK.getIntrinsicWidth(), drawableK.getIntrinsicHeight());
                    d dVar = new d(drawableK, strG);
                    f(spannableStringBuilder, dVar);
                    dVar.c(tag);
                    this.x.add(dVar);
                } else {
                    spannableStringBuilder.append((CharSequence) strG);
                }
            }
            getText().clear();
            getText().append((CharSequence) spannableStringBuilder);
            setMovementMethod(LinkMovementMethod.getInstance());
            setSelection(spannableStringBuilder.length());
            if (this.z == null || str.equals(this.g)) {
                return;
            }
            this.z.a(j(this.x));
        }
    }

    private static CharSequence[] i(List<d> list) {
        int size = list.size();
        CharSequence[] charSequenceArr = new CharSequence[size];
        for (int i = 0; i < size; i++) {
            charSequenceArr[i] = list.get(i).getSource();
        }
        return charSequenceArr;
    }

    private static List<String> j(List<d> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSource());
        }
        return arrayList;
    }

    private Drawable k(View view) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Canvas canvas = new Canvas(Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888));
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
        view.setDrawingCacheEnabled(true);
        Bitmap bitmapCopy = view.getDrawingCache().copy(Bitmap.Config.ARGB_8888, true);
        view.destroyDrawingCache();
        return new BitmapDrawable(getResources(), bitmapCopy);
    }

    private TextView l(String str) {
        TextView textView = new TextView(getContext());
        if (getWidth() > 0) {
            textView.setMaxWidth(getWidth() - 50);
        }
        textView.setText(str);
        textView.setTextSize(0, this.j);
        textView.setTextColor(this.i);
        textView.setPadding(this.r, this.t, this.s, this.u);
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setBackground(this.k);
        } else {
            textView.setBackgroundDrawable(this.k);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(this.m, (Drawable) null, this.o, (Drawable) null);
        textView.setCompoundDrawablePadding(this.q);
        return textView;
    }

    private int m(Context context, int i) {
        return Build.VERSION.SDK_INT >= 23 ? androidx.core.content.a.d(context, i) : context.getResources().getColor(i);
    }

    private String n(String str) {
        StringBuilder sb = new StringBuilder();
        for (Tag tag : this.y) {
            if (tag.h()) {
                sb.append(tag.g());
                sb.append(this.f12233f);
            }
        }
        return str.replace(sb.toString(), BuildConfig.FLAVOR);
    }

    private void o(AttributeSet attributeSet, int i, int i2) {
        Context context = getContext();
        if (attributeSet == null) {
            this.v = false;
            this.i = m(context, mabbas007.tagsedittext.a.f12239a);
            this.j = mabbas007.tagsedittext.e.a.b(context, mabbas007.tagsedittext.b.f12242c);
            this.k = androidx.core.content.a.f(context, mabbas007.tagsedittext.c.f12243a);
            this.o = androidx.core.content.a.f(context, mabbas007.tagsedittext.c.f12244b);
            this.q = mabbas007.tagsedittext.e.a.b(context, mabbas007.tagsedittext.b.f12240a);
            int i3 = mabbas007.tagsedittext.b.f12241b;
            this.s = mabbas007.tagsedittext.e.a.b(context, i3);
            this.r = mabbas007.tagsedittext.e.a.b(context, i3);
            this.t = mabbas007.tagsedittext.e.a.b(context, i3);
            this.u = mabbas007.tagsedittext.e.a.b(context, i3);
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mabbas007.tagsedittext.d.f12245a, i, i2);
            try {
                this.v = typedArrayObtainStyledAttributes.getBoolean(mabbas007.tagsedittext.d.f12246b, false);
                this.i = typedArrayObtainStyledAttributes.getColor(mabbas007.tagsedittext.d.k, m(context, mabbas007.tagsedittext.a.f12239a));
                this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(mabbas007.tagsedittext.d.l, mabbas007.tagsedittext.e.a.b(context, mabbas007.tagsedittext.b.f12242c));
                this.k = typedArrayObtainStyledAttributes.getDrawable(mabbas007.tagsedittext.d.f12247c);
                this.o = typedArrayObtainStyledAttributes.getDrawable(mabbas007.tagsedittext.d.f12250f);
                this.m = typedArrayObtainStyledAttributes.getDrawable(mabbas007.tagsedittext.d.f12248d);
                this.q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(mabbas007.tagsedittext.d.f12249e, mabbas007.tagsedittext.e.a.b(context, mabbas007.tagsedittext.b.f12240a));
                int i4 = mabbas007.tagsedittext.d.i;
                int i5 = mabbas007.tagsedittext.b.f12241b;
                this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, mabbas007.tagsedittext.e.a.b(context, i5));
                this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(mabbas007.tagsedittext.d.h, mabbas007.tagsedittext.e.a.b(context, i5));
                this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(mabbas007.tagsedittext.d.j, mabbas007.tagsedittext.e.a.b(context, i5));
                this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(mabbas007.tagsedittext.d.g, mabbas007.tagsedittext.e.a.b(context, i5));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        setMovementMethod(LinkMovementMethod.getInstance());
        setInputType(655361);
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Editable editable, d dVar, boolean z) {
        Tag tagB = dVar.b();
        int iF = tagB.f();
        int iE = tagB.e();
        int length = dVar.getSource().length() + (z ? 1 : 0);
        editable.replace(iF, iF + length, BuildConfig.FLAVOR);
        int size = this.y.size();
        for (int i = iE + 1; i < size; i++) {
            Tag tag = this.y.get(i);
            tag.i(i - 1);
            tag.j(tag.f() - length);
        }
        this.y.remove(iE);
        this.x.remove(iE);
        e eVar = this.z;
        if (eVar == null) {
            return;
        }
        eVar.a(j(this.x));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        e eVar;
        this.h = false;
        Editable text = getText();
        String string = text.toString();
        boolean zEndsWith = string.endsWith("\n");
        boolean z = this.g.length() > string.length();
        if (this.g.endsWith(this.f12233f) && !string.endsWith("\n") && z && !this.x.isEmpty()) {
            List<d> list = this.x;
            d dVar = list.get(list.size() - 1);
            Tag tagB = dVar.b();
            if (tagB.f() + tagB.g().length() == string.length()) {
                p(text, dVar, false);
                string = text.toString();
            }
        }
        if (getFilter() != null) {
            performFiltering(n(string), 0);
        }
        if (string.endsWith("\n") || (!this.v && string.endsWith(this.f12233f) && !z)) {
            h(string);
        }
        this.g = getText().toString();
        this.h = true;
        if (!zEndsWith || (eVar = this.z) == null) {
            return;
        }
        eVar.b();
    }

    private void r(String str) {
        String strN = n(str);
        if (TextUtils.isEmpty(strN) || strN.equals("\n")) {
            return;
        }
        boolean z = strN.endsWith("\n") || (!this.v && strN.endsWith(this.f12233f));
        if (z) {
            strN = strN.substring(0, strN.length() - 1).trim();
        }
        Tag tag = new Tag((a) null);
        tag.k(strN);
        tag.l(z);
        int size = this.y.size();
        if (size <= 0) {
            tag.i(0);
            tag.j(0);
        } else {
            Tag tag2 = this.y.get(size - 1);
            tag.i(size);
            tag.j(tag2.f() + tag2.g().length() + 1);
        }
        this.y.add(tag);
    }

    public List<String> getTags() {
        return j(this.x);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Context context = getContext();
        Bundle bundle = (Bundle) parcelable;
        this.i = bundle.getInt("tagsTextColor", this.i);
        int i = bundle.getInt("tagsBackground", this.l);
        this.l = i;
        if (i != 0) {
            this.k = androidx.core.content.a.f(context, i);
        }
        this.j = bundle.getFloat("tagsTextSize", this.j);
        int i2 = bundle.getInt("leftDrawable", this.n);
        this.n = i2;
        if (i2 != 0) {
            this.m = androidx.core.content.a.f(context, i2);
        }
        int i3 = bundle.getInt("rightDrawable", this.p);
        this.p = i3;
        if (i3 != 0) {
            this.o = androidx.core.content.a.f(context, i3);
        }
        this.q = bundle.getInt("drawablePadding", this.q);
        this.v = bundle.getBoolean("allowSpacesInTags", this.v);
        this.g = bundle.getString("lastString");
        Parcelable[] parcelableArray = bundle.getParcelableArray("tags");
        if (parcelableArray != null) {
            Tag[] tagArr = new Tag[parcelableArray.length];
            System.arraycopy(parcelableArray, 0, tagArr, 0, parcelableArray.length);
            ArrayList arrayList = new ArrayList();
            this.y = arrayList;
            Collections.addAll(arrayList, tagArr);
            g(this.y);
            this.A.afterTextChanged(getText());
        }
        Parcelable parcelable2 = bundle.getParcelable("superState");
        this.w = true;
        super.onRestoreInstanceState(parcelable2);
        this.w = false;
        String string = bundle.getString("underConstructionTag");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        getText().append((CharSequence) string);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        Tag[] tagArr = new Tag[this.y.size()];
        this.y.toArray(tagArr);
        bundle.putParcelableArray("tags", tagArr);
        bundle.putString("lastString", this.g);
        bundle.putString("underConstructionTag", n(getText().toString()));
        bundle.putInt("tagsTextColor", this.i);
        bundle.putInt("tagsBackground", this.l);
        bundle.putFloat("tagsTextSize", this.j);
        bundle.putInt("leftDrawable", this.n);
        bundle.putInt("rightDrawable", this.p);
        bundle.putInt("drawablePadding", this.q);
        bundle.putBoolean("allowSpacesInTags", this.v);
        return bundle;
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i, int i2) {
        if (getText() != null) {
            setSelection(getText().length());
        } else {
            super.onSelectionChanged(i, i2);
        }
    }

    public void setCloseDrawableLeft(int i) {
        this.m = androidx.core.content.a.f(getContext(), i);
        this.n = i;
        setTags(i(this.x));
    }

    public void setCloseDrawablePadding(int i) {
        this.q = mabbas007.tagsedittext.e.a.b(getContext(), i);
        setTags(i(this.x));
    }

    public void setCloseDrawableRight(int i) {
        this.o = androidx.core.content.a.f(getContext(), i);
        this.p = i;
        setTags(i(this.x));
    }

    public void setSeparator(String str) {
        this.f12233f = str;
    }

    public void setTags(CharSequence... charSequenceArr) {
        this.x.clear();
        this.y.clear();
        int length = charSequenceArr != null ? charSequenceArr.length : 0;
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            Tag tag = new Tag((a) null);
            tag.i(i);
            tag.j(length2);
            String strTrim = this.v ? charSequenceArr[i].toString().trim() : charSequenceArr[i].toString().replaceAll(" ", BuildConfig.FLAVOR);
            tag.k(strTrim);
            tag.l(true);
            this.y.add(tag);
            length2 += strTrim.length() + 1;
        }
        g(this.y);
        this.A.afterTextChanged(getText());
    }

    public void setTagsBackground(int i) {
        this.k = androidx.core.content.a.f(getContext(), i);
        this.l = i;
        setTags(i(this.x));
    }

    public void setTagsListener(e eVar) {
        this.z = eVar;
    }

    public void setTagsTextColor(int i) {
        this.i = m(getContext(), i);
        setTags(i(this.x));
    }

    public void setTagsTextSize(int i) {
        this.j = mabbas007.tagsedittext.e.a.a(getContext(), i);
        setTags(i(this.x));
    }

    public void setTagsWithSpacesEnabled(boolean z) {
        this.v = z;
        setTags(i(this.x));
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.w) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            super.setText(charSequence, bufferType);
            return;
        }
        boolean z = this.v;
        String string = charSequence.toString();
        String strTrim = z ? string.trim() : string.replaceAll(" ", BuildConfig.FLAVOR);
        a aVar = null;
        if (this.y.isEmpty()) {
            Tag tag = new Tag(aVar);
            tag.i(0);
            tag.j(0);
            tag.k(strTrim);
            tag.l(true);
            this.y.add(tag);
        } else {
            int size = this.y.size();
            Tag tag2 = this.y.get(size - 1);
            if (tag2.h()) {
                Tag tag3 = new Tag(aVar);
                tag3.i(size);
                tag3.j(tag2.f() + tag2.g().length() + 1);
                tag3.k(strTrim);
                tag3.l(true);
                this.y.add(tag3);
            } else {
                tag2.k(strTrim);
                tag2.l(true);
            }
        }
        g(this.y);
        this.A.afterTextChanged(getText());
    }

    public void setTags(String[] strArr) {
        this.x.clear();
        this.y.clear();
        int length = strArr != null ? strArr.length : 0;
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            Tag tag = new Tag((a) null);
            tag.i(i);
            tag.j(length2);
            String strTrim = this.v ? strArr[i].trim() : strArr[i].replaceAll(" ", BuildConfig.FLAVOR);
            tag.k(strTrim);
            tag.l(true);
            this.y.add(tag);
            length2 += strTrim.length() + 1;
        }
        g(this.y);
        this.A.afterTextChanged(getText());
    }
}
