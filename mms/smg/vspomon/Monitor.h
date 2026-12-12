/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: Monitor.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MONITOR_H
#define MONITOR_H

#include <unistd.h>
#include "MonitorConf.h"
#include "SMGRouteHelper.h"
#include "SMGRouteManager.h"
#include "MessageQueue.h"
#include "MessageSourceFactory.h"
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageProducer.h"
#include "MessageConsumer.h"
#include "XMLParseHelper.h"
#include "SignalHandler.h"
#include "SIGHUPHandler.h"
#include "SIGPIPEHandler.h"
#include "SIGTERMHandler.h"
#include "SIGUSR1Handler.h"
#include "SIGINTHandler.h"

class Monitor {
public:
    /**
     * ThreadWorker Types
     */
    enum THDTypes {
        MSGProducer,
        MSGConsumer,
    };

    /**
     * Constructor
     * Set config file,
     * Set how many threads should be created
     */
    Monitor(string confFile, int threadNum = 2);

    /**
     * Deconstructor
     */
    ~Monitor();

    /**
     * Monitor Initilizaiton 
     * Build Monitor configuration
     */
    int init();

    /**
     * Get Monitor VSPID
     */
    string getVSPId();

    /**
     * Set how many threads should be created
     */
    //void setThreadNum(int threadNum);

    /**
     * Start running Monitor 
     */
    void run();

    /**
     * Cause Monitor stop running
     */
    int stop();


private:
    bool			_ifInit;
    string			_confFile;
    //MonitorConf			_monConf;
    SMGRouteVector		_routeSet;
    MessageQueue*		_msgQueue;
    MessageSource*		_msgSource;

    // Process ID
    pid_t                       _pid;

    // threads number
    int				_threadNum;

    // array to save threads id
    int**			_threadStatus;
    int**                       _threadTypes;
    ThreadWorker**		_threads;

    /**
     * Initialize Route Set
     */
    int initRoute();

    /**
     * Initialize Attribute/Value Dictionaries
     */
    int initDict();

    /**
     * Build Threads to process message
     * Each type of Thread is responsible for one thing.
     */
    void buildThreads();

    /**
     * Rebuild a Thread when the old one meets error and exits.
     */
    void rebuildThread(int i);

};

#endif
