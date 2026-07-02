# Trade Log

A desktop trade journaling application built in Java (Swing) with a MySQL backend. Records individual trades, calculates performance KPIs, and — unlike most basic trade loggers — tags each trade with the emotional state behind it (Happy, Sad, Uncertain, FOMO) so patterns in decision-making become visible, not just profit/loss.

Originally built as part of a BSc Computer Science dissertation project.

## Features

- **Dashboard**: account balance, win rate, loss rate, and profit factor, computed from stored trade records
- **Trade log**: full CRUD (create, read, update, delete) on trade entries, backed by MySQL via JDBC
- **Emotion tracking**: every trade is tagged with the trader's emotional state, charted over time against gains/losses
- **Gains/Loss chart**: monthly profit and loss breakdown
- **Live market chart**: embedded TradingView chart for reference while logging trades

## Screenshots

**Dashboard**
![Dashboard](screenshots/dashboard.png)

**Emotion-tagged trade analytics**
![Emotions Chart](screenshots/emotions-chart.png)

**Trade log (CRUD)**
![Trade Log](screenshots/trade-log.png)

**Market chart**
![TradingView Chart](screenshots/tradingview-chart.png)

## Tech Stack

- **Language**: Java
- **UI**: Java Swing (custom-built components — charts, gauges, tables, scrollbars)
- **Database**: MySQL, accessed via JDBC (`mysql-connector-j`)
- **Build**: Ant (NetBeans project)

## Project Structure

```
src/com/tj/
  main/        entry point
  form/        application screens (dashboard, charts, notebook, etc.)
  connection/  database connection handling
  data/        database queries (insert/update/delete/select trades)
  model/       data models
  chart/       custom chart and gauge components
  swing/       custom Swing UI components (buttons, tables, scrollbars)
  cell/        custom table cell renderers
sql/
  schema.sql   database schema — run this before first launch
config/
  db.properties.example   copy to db.properties and set your own credentials
```

## Setup

**Requirements**: JDK 17+, MySQL 8+, Ant (or open the project in NetBeans, which bundles Ant)

1. Clone the repo
   ```
   git clone https://github.com/YOUR_USERNAME/trade-log.git
   cd trade-log
   ```

2. Create the database
   ```
   mysql -u root -p < sql/schema.sql
   ```

3. Configure your database credentials
   ```
   cp config/db.properties.example config/db.properties
   ```
   Edit `config/db.properties` and set your own `db.user` / `db.password`. This file is gitignored and will not be committed.

4. Build and run
   - Open the project in NetBeans and run it, **or**
   - Build with Ant from the command line:
     ```
     ant run
     ```

## Known Issues

- No automated tests yet.
- Credentials are read from a local properties file rather than a proper secrets manager — acceptable for a local single-user desktop app, not for anything networked or multi-user.
- Win/loss rate gauges truncate decimals (e.g. 59.09% displays as 59%), so the two can sum to 99%.

## Fixed

- **Profit Factor display bug**: the dashboard previously showed profit factor as a percentage (e.g. "1%") because the correctly computed ratio was cast to `int` and fed into a 0–100% gauge. Fixed by adding decimal-precision support to `GaugeChart` (value scaled ×10 with a display divisor) and rescaling the gauge to a 5.0x cap. It now displays as a ratio (e.g. "2.8x").

## License

MIT — see [LICENSE](LICENSE).
