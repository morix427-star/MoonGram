package org.telegram.ui;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BaseFragment;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.BaseFragment;
public class AdminPanelActivity extends BaseFragment {

    @Override
    public View createView(Context context) {
        actionBar.setTitle("Админ-панель MoonGram");

        // EN: Главный контейнер
        ScrollView scrollView = new ScrollView(context);
        scrollView.setBackgroundColor(Color.parseColor("#1E1E24"));

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        // EN: Карточка баланса
        addBalanceCard(layout, "1000", "10");

        // EN: Заголовок раздела
        addSectionTitle(layout, "Стандартные подарки");

        // EN: Сетка подарков (в ряд по 3)
        LinearLayout row1 = new LinearLayout(context);
        row1.setOrientation(LinearLayout.HORIZONTAL);
        addGiftCard(row1, "Love Heart", "15 ⭐");
        addGiftCard(row1, "Teddy", "15 ⭐");
        addGiftCard(row1, "Gift Box", "25 ⭐");
        layout.addView(row1);

        LinearLayout row2 = new LinearLayout(context);
        row2.setOrientation(LinearLayout.HORIZONTAL);
        addGiftCard(row2, "Rose", "25 ⭐");
        addGiftCard(row2, "Cake", "50 ⭐");
        addGiftCard(row2, "Rocket", "50 ⭐");
        layout.addView(row2);

        // EN: Заголовок коллекционных
        addSectionTitle(layout, "Коллекционные подарки");

        LinearLayout row3 = new LinearLayout(context);
        row3.setOrientation(LinearLayout.HORIZONTAL);
        addGiftCard(row3, "Plush Pepe", "~6,099 G");
        addGiftCard(row3, "Durov Cap", "~430 G");
        addGiftCard(row3, "Astral Shard", "~149 G");
        layout.addView(row3);

        scrollView.addView(layout);
        return scrollView;
    }

    private void addBalanceCard(LinearLayout parent, String stars, String gram) {
        LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setBackgroundColor(Color.parseColor("#2C2C35"));
        card.setPadding(32, 32, 32, 32);
        card.setGravity(Gravity.CENTER_VERTICAL);

        TextView label = new TextView(getContext());
        label.setText("Мой баланс:");
        label.setTextColor(Color.parseColor("#9E9E9E"));
        label.setTextSize(16);
        label.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView value = new TextView(getContext());
        value.setText(stars + " ⭐ | " + gram + " G");
        value.setTextColor(Color.parseColor("#8A7CF6"));
        value.setTextSize(16);
        value.setTypeface(null, Typeface.BOLD);

        card.addView(label);
        card.addView(value);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = 32;
        parent.addView(card, params);
    }

    private void addSectionTitle(LinearLayout parent, String text) {
        TextView title = new TextView(getContext());
        title.setText(text);
        title.setTextColor(Color.parseColor("#8A7CF6"));
        title.setTextSize(18);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 24, 0, 24);
        parent.addView(title);
    }

    private void addGiftCard(LinearLayout parent, String name, String price) {
        LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(Color.parseColor("#2C2C35"));
        card.setPadding(16, 16, 16, 16);
        card.setGravity(Gravity.CENTER);

        TextView icon = new TextView(getContext());
        icon.setText("🎁");
        icon.setTextSize(24);
        icon.setGravity(Gravity.CENTER);

        TextView nameView = new TextView(getContext());
        nameView.setText(name);
        nameView.setTextColor(Color.WHITE);
        nameView.setTextSize(12);
        nameView.setGravity(Gravity.CENTER);

        TextView priceView = new TextView(getContext());
        priceView.setText(price);
        priceView.setTextColor(Color.parseColor("#8A7CF6"));
        priceView.setTextSize(11);
        priceView.setGravity(Gravity.CENTER);

        card.addView(icon);
        card.addView(nameView);
        card.addView(priceView);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        params.rightMargin = 12;
        parent.addView(card, params);
    }
                             }
