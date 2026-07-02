-- Trade Log database schema
-- Run this once against a fresh MySQL instance before starting the app:
--   mysql -u root -p < sql/schema.sql

CREATE DATABASE IF NOT EXISTS tradejournaldb;
USE tradejournaldb;

CREATE TABLE IF NOT EXISTS trade_entry (
    TradeNumber  INT AUTO_INCREMENT PRIMARY KEY,
    Date         VARCHAR(20)  NOT NULL,
    Pair         VARCHAR(20)  NOT NULL,
    TradeType    VARCHAR(10)  NOT NULL,
    Result       VARCHAR(10)  NOT NULL,
    GainAmount   INT          NOT NULL,
    Emotion      VARCHAR(20)  NOT NULL
);
