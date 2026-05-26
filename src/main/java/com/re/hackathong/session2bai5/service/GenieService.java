package com.re.hackathong.session2bai5.service;

import com.re.hackathong.session2bai5.model.WishHistory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GenieService {

    private static int wishesLeft = 3;

    private List<WishHistory> history = new ArrayList<>();

    public void checkWish() {
        if (wishesLeft <= 0) {
            throw new RuntimeException("Thần đèn đã hết lượt ước!");
        }
        wishesLeft--;
    }

    public String luckyWish() {
        checkWish();

        history.add(new WishHistory("/wish/lucky", "SUCCESS"));

        return "Hôm nay bạn sẽ gặp may mắn!";
    }

    public String createTreasure(String item) {

        checkWish();

        if (item == null || item.isEmpty()) {
            throw new IllegalArgumentException("Kho báu không hợp lệ!");
        }

        history.add(new WishHistory("/wish/treasure", "SUCCESS"));

        return "Kho báu " + item + " đã được tạo!";
    }

    public List<WishHistory> getHistory() {
        return history;
    }
}