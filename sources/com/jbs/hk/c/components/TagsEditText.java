package com.jbs.hk.c.components;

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
import android.widget.Toast;
import com.jbs.hk.c.R;
import com.jbs.hk.c.f.t;
import com.jbs.hk.c.k.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class TagsEditText extends AutoCompleteTextView {
    private Integer[] A;
    private boolean B;
    private final TextWatcher C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f10158f;
    private String g;
    private boolean h;
    private int i;
    private float j;
    private int k;
    private Drawable l;
    private int m;
    private Drawable n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private List<d> w;
    private List<Tag> x;
    private e y;
    private Context z;

    private static final class Tag implements Parcelable {
        public static final Parcelable.Creator<Tag> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10159f;
        private int g;
        private String h;
        private boolean i;
        private int j;

        class a implements Parcelable.Creator {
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
        public int f() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int g() {
            return this.f10159f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(int i) {
            this.g = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(int i) {
            this.f10159f = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int e() {
            return this.j;
        }

        public String h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public void j(int i) {
            this.j = i;
        }

        public void m(String str) {
            this.h = str;
        }

        public void n(boolean z) {
            this.i = z;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f10159f);
            parcel.writeInt(this.g);
            parcel.writeString(this.h);
            parcel.writeInt(this.j);
            parcel.writeInt(this.i ? 1 : 0);
        }

        private Tag() {
        }

        protected Tag(Parcel parcel) {
            this.f10159f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readString();
            this.j = parcel.readInt();
            this.i = parcel.readInt() == 1;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TagsEditText.this.h) {
                TagsEditText.this.r();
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
            tagsEditText.addTextChangedListener(tagsEditText.C);
            TagsEditText.this.C.afterTextChanged(TagsEditText.this.getText());
        }
    }

    class c extends ClickableSpan {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f10162f;

        c(d dVar) {
            this.f10162f = dVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Editable text = ((EditText) view).getText();
            TagsEditText.this.h = false;
            TagsEditText.this.q(text, this.f10162f, true);
            TagsEditText.this.h = true;
            if (TagsEditText.this.y != null) {
                TagsEditText.this.y.c(this.f10162f.getSource());
            }
        }
    }

    private static final class d extends ImageSpan {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Tag f10163f;

        public d(Drawable drawable, String str) {
            super(drawable, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(Tag tag) {
            this.f10163f = tag;
        }

        public Tag b() {
            return this.f10163f;
        }
    }

    public interface e {
        void a(Collection<String> collection);

        void b();

        void c(String str);
    }

    public TagsEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10158f = " ";
        this.g = BuildConfig.FLAVOR;
        this.h = true;
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.u = false;
        this.v = false;
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.A = new Integer[]{Integer.valueOf(R.color.blue), Integer.valueOf(R.color.color_monday), Integer.valueOf(R.color.color_thursday), Integer.valueOf(R.color.color_tuesday), Integer.valueOf(R.color.color_saturday), Integer.valueOf(R.color.color_sunday), Integer.valueOf(R.color.color_Sep), Integer.valueOf(R.color.color_friday), Integer.valueOf(R.color.color_wednesday), Integer.valueOf(R.color.color_Jan), Integer.valueOf(R.color.color_feb), Integer.valueOf(R.color.color_Mar), Integer.valueOf(R.color.color_May), Integer.valueOf(R.color.color_Apr), Integer.valueOf(R.color.color_Jul), Integer.valueOf(R.color.color_June), Integer.valueOf(R.color.color_Oct), Integer.valueOf(R.color.color_Dec), Integer.valueOf(R.color.color_Nov)};
        this.B = true;
        this.C = new a();
        p(attributeSet, 0, 0);
        this.z = context;
    }

    private void g(SpannableStringBuilder spannableStringBuilder, d dVar) {
        String source = dVar.getSource();
        spannableStringBuilder.append((CharSequence) source).append((CharSequence) this.f10158f);
        int length = spannableStringBuilder.length();
        int length2 = length - (source.length() + 1);
        int i = length - 1;
        spannableStringBuilder.setSpan(dVar, length2, i, 33);
        spannableStringBuilder.setSpan(new c(dVar), length2, i, 33);
    }

    private void h(List<Tag> list) {
        this.h = false;
        getText().clear();
        Iterator<Tag> it = list.iterator();
        while (it.hasNext()) {
            getText().append((CharSequence) it.next().h()).append((CharSequence) this.f10158f);
        }
        String string = getText().toString();
        this.g = string;
        if (!TextUtils.isEmpty(string)) {
            getText().append("\n");
        }
        this.h = true;
    }

    private void i(String str) {
        if (str.length() != 0) {
            s(str);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator<d> it = this.w.iterator();
            while (it.hasNext()) {
                g(spannableStringBuilder, it.next());
            }
            int size = this.x.size();
            for (int size2 = this.w.size(); size2 < size; size2++) {
                Tag tag = this.x.get(size2);
                String strH = tag.h();
                tag.e();
                if (tag.i()) {
                    TextView textViewM = m(strH, R.color.hk_green);
                    if (textViewM != null) {
                        Drawable drawableL = l(textViewM);
                        drawableL.setBounds(0, 0, drawableL.getIntrinsicWidth(), drawableL.getIntrinsicHeight());
                        d dVar = new d(drawableL, strH);
                        g(spannableStringBuilder, dVar);
                        dVar.c(tag);
                        this.w.add(dVar);
                    }
                } else {
                    spannableStringBuilder.append((CharSequence) strH);
                }
            }
            getText().clear();
            getText().append((CharSequence) spannableStringBuilder);
            setMovementMethod(LinkMovementMethod.getInstance());
            setSelection(spannableStringBuilder.length());
            if (this.y == null || str.equals(this.g)) {
                return;
            }
            this.y.a(k(this.w));
        }
    }

    private static CharSequence[] j(List<d> list) {
        int size = list.size();
        CharSequence[] charSequenceArr = new CharSequence[size];
        for (int i = 0; i < size; i++) {
            charSequenceArr[i] = list.get(i).getSource();
        }
        return charSequenceArr;
    }

    private static List<String> k(List<d> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSource());
        }
        return arrayList;
    }

    private Drawable l(View view) {
        Bitmap bitmapCopy;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Canvas canvas = new Canvas(Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888));
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
        view.setDrawingCacheEnabled(true);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache != null) {
            bitmapCopy = drawingCache.copy(Bitmap.Config.ARGB_8888, true);
        } else {
            Toast.makeText(this.z, "Max number tags reached", 0).show();
            t.p.dismiss();
            bitmapCopy = null;
        }
        view.destroyDrawingCache();
        return new BitmapDrawable(getResources(), bitmapCopy);
    }

    private TextView m(String str, int i) {
        TextView textView = new TextView(getContext());
        if (getWidth() > 0) {
            textView.setMaxWidth(getWidth() - 50);
        }
        textView.setText(str);
        textView.setTextSize(0, this.j);
        textView.setTextColor(this.i);
        textView.setPadding(this.q, this.s, this.r, this.t);
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setBackground(getResources().getDrawable(R.drawable.round_corners));
            n.w0(textView, androidx.core.content.a.d(getContext(), R.color.colorPrimaryDark));
        } else {
            textView.setBackgroundColor(getResources().getColor(this.A[0].intValue()));
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(this.l, (Drawable) null, this.n, (Drawable) null);
        textView.setCompoundDrawablePadding(this.p);
        return textView;
    }

    private int n(Context context, int i) {
        return Build.VERSION.SDK_INT >= 23 ? androidx.core.content.a.d(context, i) : context.getResources().getColor(i);
    }

    private String o(String str) {
        StringBuilder sb = new StringBuilder();
        for (Tag tag : this.x) {
            if (tag.i()) {
                sb.append(tag.h());
                sb.append(this.f10158f);
            }
        }
        return str.replace(sb.toString(), BuildConfig.FLAVOR);
    }

    private void p(AttributeSet attributeSet, int i, int i2) {
        Context context = getContext();
        if (attributeSet == null) {
            this.u = false;
            this.i = n(context, R.color.defaultTagsTextColor);
            this.j = mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsTextSize);
            androidx.core.content.a.f(context, R.drawable.oval);
            this.n = androidx.core.content.a.f(context, R.drawable.tag_close);
            this.p = mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsCloseImagePadding);
            this.r = mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding);
            this.q = mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding);
            this.s = mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding);
            this.t = mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding);
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mabbas007.tagsedittext.d.f12245a, i, i2);
            try {
                this.u = typedArrayObtainStyledAttributes.getBoolean(0, false);
                this.i = typedArrayObtainStyledAttributes.getColor(9, n(context, R.color.defaultTagsTextColor));
                this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsTextSize));
                typedArrayObtainStyledAttributes.getDrawable(1);
                this.n = typedArrayObtainStyledAttributes.getDrawable(4);
                this.l = typedArrayObtainStyledAttributes.getDrawable(2);
                this.p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsCloseImagePadding));
                this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding));
                this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding));
                this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding));
                this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, mabbas007.tagsedittext.e.a.b(context, R.dimen.defaultTagsPadding));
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
    public void q(Editable editable, d dVar, boolean z) {
        if (this.B) {
            Tag tagB = dVar.b();
            int iG = tagB.g();
            int iF = tagB.f();
            int length = dVar.getSource().length() + (z ? 1 : 0);
            editable.replace(iG, iG + length, BuildConfig.FLAVOR);
            int size = this.x.size();
            for (int i = iF + 1; i < size; i++) {
                Tag tag = this.x.get(i);
                tag.k(i - 1);
                tag.l(tag.g() - length);
            }
            this.x.remove(iF);
            this.w.remove(iF);
            e eVar = this.y;
            if (eVar != null) {
                eVar.a(k(this.w));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        e eVar;
        this.h = false;
        Editable text = getText();
        String string = text.toString();
        boolean zEndsWith = string.endsWith("\n");
        boolean z = this.g.length() > string.length();
        if (this.g.endsWith(this.f10158f) && !string.endsWith("\n") && z && !this.w.isEmpty()) {
            List<d> list = this.w;
            d dVar = list.get(list.size() - 1);
            Tag tagB = dVar.b();
            if (tagB.g() + tagB.h().length() == string.length()) {
                q(text, dVar, false);
                string = text.toString();
            }
        }
        if (getFilter() != null) {
            performFiltering(o(string), 0);
        }
        if (string.endsWith("\n") || (!this.u && string.endsWith(this.f10158f) && !z)) {
            i(string);
        }
        this.g = getText().toString();
        this.h = true;
        if (!zEndsWith || (eVar = this.y) == null) {
            return;
        }
        eVar.b();
    }

    private void s(String str) {
        String strO = o(str);
        if (TextUtils.isEmpty(strO) || strO.equals("\n")) {
            return;
        }
        boolean z = strO.endsWith("\n") || (!this.u && strO.endsWith(this.f10158f));
        if (z) {
            strO = strO.substring(0, strO.length() - 1).trim();
        }
        Tag tag = new Tag((a) null);
        tag.m(strO);
        tag.n(z);
        int size = this.x.size();
        if (size <= 0) {
            tag.k(0);
            tag.l(0);
        } else {
            Tag tag2 = this.x.get(size - 1);
            tag.k(size);
            tag.l(tag2.g() + tag2.h().length() + 1);
        }
        this.x.add(tag);
    }

    public List<String> getTags() {
        return k(this.w);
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
        int i = bundle.getInt("tagsBackground", this.k);
        this.k = i;
        if (i != 0) {
            androidx.core.content.a.f(context, i);
        }
        this.j = bundle.getFloat("tagsTextSize", this.j);
        int i2 = bundle.getInt("leftDrawable", this.m);
        this.m = i2;
        if (i2 != 0) {
            this.l = androidx.core.content.a.f(context, i2);
        }
        int i3 = bundle.getInt("rightDrawable", this.o);
        this.o = i3;
        if (i3 != 0) {
            this.n = androidx.core.content.a.f(context, i3);
        }
        this.p = bundle.getInt("drawablePadding", this.p);
        this.u = bundle.getBoolean("allowSpacesInTags", this.u);
        this.g = bundle.getString("lastString");
        Parcelable[] parcelableArray = bundle.getParcelableArray("tags");
        if (parcelableArray != null) {
            Tag[] tagArr = new Tag[parcelableArray.length];
            System.arraycopy(parcelableArray, 0, tagArr, 0, parcelableArray.length);
            ArrayList arrayList = new ArrayList();
            this.x = arrayList;
            Collections.addAll(arrayList, tagArr);
            h(this.x);
            this.C.afterTextChanged(getText());
        }
        Parcelable parcelable2 = bundle.getParcelable("superState");
        this.v = true;
        super.onRestoreInstanceState(parcelable2);
        this.v = false;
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
        Tag[] tagArr = new Tag[this.x.size()];
        this.x.toArray(tagArr);
        bundle.putParcelableArray("tags", tagArr);
        bundle.putString("lastString", this.g);
        bundle.putString("underConstructionTag", o(getText().toString()));
        bundle.putInt("tagsTextColor", this.i);
        bundle.putInt("tagsBackground", this.k);
        bundle.putFloat("tagsTextSize", this.j);
        bundle.putInt("leftDrawable", this.m);
        bundle.putInt("rightDrawable", this.o);
        bundle.putInt("drawablePadding", this.p);
        bundle.putBoolean("allowSpacesInTags", this.u);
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
        this.l = androidx.core.content.a.f(getContext(), i);
        this.m = i;
        setTags(j(this.w));
    }

    public void setCloseDrawablePadding(int i) {
        this.p = mabbas007.tagsedittext.e.a.b(getContext(), i);
        setTags(j(this.w));
    }

    public void setCloseDrawableRight(int i) {
        this.n = androidx.core.content.a.f(getContext(), i);
        this.o = i;
        setTags(j(this.w));
    }

    public void setRemoved(boolean z) {
        this.B = z;
    }

    public void setSeparator(String str) {
        this.f10158f = str;
    }

    public void setTags(CharSequence... charSequenceArr) {
        this.w.clear();
        this.x.clear();
        int length = charSequenceArr != null ? charSequenceArr.length : 0;
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            Tag tag = new Tag((a) null);
            tag.k(i);
            tag.l(length2);
            String strTrim = this.u ? charSequenceArr[i].toString().trim() : charSequenceArr[i].toString().replaceAll(" ", BuildConfig.FLAVOR);
            tag.m(strTrim);
            tag.n(true);
            this.x.add(tag);
            length2 += strTrim.length() + 1;
        }
        h(this.x);
        this.C.afterTextChanged(getText());
    }

    public void setTagsBackground(int i) {
        androidx.core.content.a.f(getContext(), i);
        this.k = i;
        setTags(j(this.w));
    }

    public void setTagsListener(e eVar) {
        this.y = eVar;
    }

    public void setTagsTextColor(int i) {
        this.i = n(getContext(), i);
        setTags(j(this.w));
    }

    public void setTagsTextSize(int i) {
        this.j = mabbas007.tagsedittext.e.a.a(getContext(), i);
        setTags(j(this.w));
    }

    public void setTagsWithSpacesEnabled(boolean z) {
        this.u = z;
        setTags(j(this.w));
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.v) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            super.setText(charSequence, bufferType);
            return;
        }
        boolean z = this.u;
        String string = charSequence.toString();
        String strTrim = z ? string.trim() : string.replaceAll(" ", BuildConfig.FLAVOR);
        a aVar = null;
        if (this.x.isEmpty()) {
            Tag tag = new Tag(aVar);
            tag.k(0);
            tag.l(0);
            tag.m(strTrim);
            tag.j(R.color.red);
            tag.n(true);
            this.x.add(tag);
        } else {
            int size = this.x.size();
            Tag tag2 = this.x.get(size - 1);
            if (tag2.i()) {
                Tag tag3 = new Tag(aVar);
                tag3.k(size);
                tag3.l(tag2.g() + tag2.h().length() + 1);
                tag3.m(strTrim);
                tag3.j(R.color.red);
                tag3.n(true);
                this.x.add(tag3);
            } else {
                tag2.m(strTrim);
                tag2.n(true);
            }
        }
        h(this.x);
        this.C.afterTextChanged(getText());
    }

    public void setTags(String[] strArr) {
        this.w.clear();
        this.x.clear();
        int length = strArr != null ? strArr.length : 0;
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            Tag tag = new Tag((a) null);
            tag.k(i);
            tag.l(length2);
            String strTrim = this.u ? strArr[i].trim() : strArr[i].replaceAll(" ", BuildConfig.FLAVOR);
            tag.m(strTrim);
            tag.n(true);
            this.x.add(tag);
            length2 += strTrim.length() + 1;
        }
        h(this.x);
        this.C.afterTextChanged(getText());
    }

    public void setTags(List<String> list) {
        this.w.clear();
        this.x.clear();
        int size = list != null ? list.size() : 0;
        int length = 0;
        for (int i = 0; i < size; i++) {
            Tag tag = new Tag((a) null);
            tag.k(i);
            tag.l(length);
            String strTrim = this.u ? list.get(i).trim() : list.get(i).replaceAll(" ", BuildConfig.FLAVOR);
            tag.m(strTrim);
            tag.n(true);
            this.x.add(tag);
            length += strTrim.length() + 1;
        }
        h(this.x);
        this.C.afterTextChanged(getText());
    }
}
