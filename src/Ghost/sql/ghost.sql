# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

# MySQL-Front Dump 2.0
#
# Host: 211.78.82.43   Database: CHT
#--------------------------------------------------------
# Server version 3.23.40-log
 
 
#
# Table structure for table 'GAMECODE'
#
 
CREATE TABLE `GAMECODE` (
  `GAME_SERIAL` int(11) default NULL,
  `GAME_METHOD` varchar(15) default NULL,
  `GAME_CODE` char(2) default NULL,
  `GAME_NAME` varchar(20) default NULL
) TYPE=MyISAM;
 
 
 
#
# Table structure for table 'GHOST'
#
 
CREATE TABLE `GHOST` (
  `MB_SERIAL` int(10) default NULL,
  `MB_MOBILE` varchar(20) default NULL,
  `ENEMY_MOBILE` varchar(20) default NULL,
  `GHOST_PHASE` int(10) default NULL,
  `GHOST_ACTION` varchar(10) default NULL,
  `GHOST_ROLE` int(10) default NULL,
  `GHOST_DATE` varchar(20) default NULL,
  `GHOST_END` char(1) default NULL,
  `GHOST_OPEN` char(1) default NULL,
  `GHOST_STATUS` char(1) default NULL,
  `LASTENEMY_MOBILE` varchar(12) default NULL
) TYPE=MyISAM;
 
 
 
#
# Table structure for table 'SMSINLOG'
#
 
CREATE TABLE `SMSINLOG` (
  `SMSIN_SERIAL` int(11) default NULL,
  `SMSIN_DATE` varchar(19) default NULL,
  `SMSIN_SENDER` varchar(20) default NULL,
  `SMSIN_RECEIVER` varchar(20) default NULL,
  `SMSIN_CONTENT` varchar(160) default NULL,
  `SMSIN_STATUS` char(1) default NULL,
  `SMSIN_ISPIC` char(1) default NULL,
  `GAME_CODE` varchar(10) default NULL
) TYPE=MyISAM;
 
 
 
#
# Table structure for table 'SMSOUTLOG'
#
 
CREATE TABLE `SMSOUTLOG` (
  `SMSOUT_SERIAL` int(11) default NULL,
  `SMSOUT_DATE` varchar(19) default NULL,
  `SMSOUT_SENDER` varchar(20) default NULL,
  `SMSOUT_RECEIVER` varchar(20) default NULL,
  `SMSOUT_CONTENT` varchar(160) default NULL,
  `SMSOUT_STATUS` char(1) default NULL,
  `SMSOUT_ISPIC` varchar(20) default NULL,
  `GAME_CODE` varchar(10) default NULL
) TYPE=MyISAM;
 

