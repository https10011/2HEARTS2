# Daymark

A cranberry calendar for the relationship. The design makes the most personal date easy to recognize in the same space people use to see what is coming next.

[Home](home.png) · [Us](us.png) · [Memories](memories.png) · [Low tide](low-tide.png) · [Empty Memories](empty-memories.png) · [Home with initials](home-no-photos.png)

[Overview board](overview.jpg) · [First generation](generated/first-pass.png) · [Refined generation](generated/refinement.png)

## Visual assessment

Cranberry carries the upper surfaces and the selected dates. The light rose calendar has enough warmth to hold the darker areas together, and the two linked date dots are a small affectionate detail. The thin separators, full row targets, and steady five-item nav feel current and easy to scan. Unlike Margin Notes or Threadline, time is a control here. Home uses a week strip, Us shows a month grid, and Memories uses month filters.

The first pass buried the calendar under multiple date actions and repeated the same filled containers. The revision replaced that with one anniversary row, open ruled memory rows, and a single empty-state action. Inside the date-focused screens, the large calendar and navigation affordances are useful. Across the whole product, making date controls the first thing people see every day could feel too much like a planner. The artboards show a fixed period around the fictional relationship date and do not show a changing month or an entirely blank dates state.

## Sparse states and native feasibility

The initials Home keeps the deliberate date-led hierarchy. The empty collection drops month filters and lets the paired dots and single Add button carry the view. For a couple who has yet to set a start date, a labeled setup row could use the spot reserved for Anniversary. A date fallback was considered and is outside the rendered set.

The calendar, filters, and list can use native layouts, static shapes, and bounded image loading. Date controls need localized weekday labels and a usable target size when seven days share one width. Preserve one clear heading per region and announce selected dates and months independently of the color.

**Decision:** Strongest for a date-led product. The calendar gives it distinct utility, with a smaller dose of warmth and personality than Little Joy.
