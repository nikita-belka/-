package service;

import model.Stone;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public final class NecklaceService {
    public List<Stone> selectNecklaceMaxValue(List<Stone> stones, int targetWeight) {
        if (targetWeight < 0) {
            return Collections.emptyList();
        }
        int W = targetWeight;
        PriceInfo[] dp = new PriceInfo[W + 1];
        dp[0] = new PriceInfo(0.0, -1, 0);
        for (int w = 1; w <= W; w++) {
            PriceInfo best = null;
            for (int i = 0; i < stones.size(); i++) {
                Stone s = stones.get(i);
                int sw = s.getWeight();
                if (sw <= w && dp[w - sw] != null) {
                    double newPrice = dp[w - sw].totalPrice + s.getPrice();
                    if (best == null || newPrice > best.totalPrice) {
                        best = new PriceInfo(newPrice, i, w - sw);
                    }
                }
            }
            dp[w] = best;
        }
        if (dp[W] == null) {
            return Collections.emptyList();
        }
        List<Stone> result = new ArrayList<>();
        int cur = W;
        while (cur > 0) {
            PriceInfo info = dp[cur];
            if (info == null || info.lastIndex < 0) {
                break;
            }
            Stone st = stones.get(info.lastIndex);
            result.add(st);
            cur = info.prevWeight;
        }
        return result;
    }

    public double totalPrice(List<Stone> necklace) {
        return necklace.stream().mapToDouble(Stone::getPrice).sum();
    }

    public int totalWeight(List<Stone> necklace) {
        return necklace.stream().mapToInt(Stone::getWeight).sum();
    }

    public List<Stone> sortByPriceDesc(List<Stone> necklace) {
        return necklace.stream()
                .sorted(Comparator.comparingDouble(Stone::getPrice).reversed())
                .collect(Collectors.toList());
    }

    public List<Stone> sortByWeightAsc(List<Stone> necklace) {
        return necklace.stream()
                .sorted(Comparator.comparingInt(Stone::getWeight))
                .collect(Collectors.toList());
    }

    public List<Stone> findByTransparencyRange(List<Stone> necklace, double min, double max) {
        double lower = Math.min(min, max);
        double upper = Math.max(min, max);
        return necklace.stream()
                .filter(s -> s.getTransparency() >= lower && s.getTransparency() <= upper)
                .collect(Collectors.toList());
    }

    private static final class PriceInfo {
        final double totalPrice;
        final int lastIndex;
        final int prevWeight;

        PriceInfo(double totalPrice, int lastIndex, int prevWeight) {
            this.totalPrice = totalPrice;
            this.lastIndex = lastIndex;
            this.prevWeight = prevWeight;
        }
    }
}
