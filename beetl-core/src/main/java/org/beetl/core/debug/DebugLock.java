package org.beetl.core.debug;

import org.beetl.core.statement.Statement;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DebugLock {
	private final Lock lock = new ReentrantLock();
	private final Condition condition = lock.newCondition();
	protected DebugContext  debugContext;
	public DebugLock(DebugContext  debugContext){
		this.debugContext = debugContext;
	}
	public void waitRun(long time, Statement nextStatement,int line){
		lock.lock();
		try {

			if(debugContext.getDebugLockListener()!=null){
				debugContext.getDebugLockListener().notifyHoldon(debugContext,debugContext.currentBlock(),nextStatement,line);
			}
			condition.await(time, TimeUnit.MILLISECONDS);
		}catch (Exception exception){
			//ignore
		}
		finally {
			lock.unlock();
		}
    }
	public void continueRun(){
		lock.lock();
		try {
			condition.signalAll();
		}catch (Exception exception){
			//ignore
		}
		finally {
			lock.unlock();
		}

	}
}
