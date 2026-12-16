# Gilded Rose: requirements (summary)

The shop's system updates every item once at the end of each day.

- Every item has `sellIn` (days left to sell it) and `quality` (how valuable it is).
- At the end of each day both values go down by 1 for normal items.
- Once the sell-by date has passed (sellIn < 0), quality goes down twice as fast.
- Quality is never negative and never more than 50.
- "Aged Brie" goes UP in quality as it gets older (twice as fast after the sell-by date).
- "Sulfuras, Hand of Ragnaros" is legendary: it never has to be sold and never changes. Its quality is 80.
- "Backstage passes" go up in quality as the concert gets closer:
  +2 when there are 10 days or less, +3 when there are 5 days or less, and drop to 0 after the concert.

New feature: "Conjured" items lose quality twice as fast as normal items.

Constraint: you may not change the `Item` class (it belongs to someone else).
