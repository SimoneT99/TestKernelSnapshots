package io.github.simonet99.UseCases.EventStreaming.Handlers;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.event.IEventHandler;

import java.awt.AWTException;
import java.awt.GraphicsEnvironment;
import java.awt.SystemTray;
import java.awt.TrayIcon;
import java.awt.image.BufferedImage;

/**
 * Throwaway event handler
 */
public final class WindowsNotificationHandler implements IEventHandler<TodoItemClosed> {

    @Override
    public void handle(TodoItemClosed todoItemClosed) {
        if (GraphicsEnvironment.isHeadless() || !SystemTray.isSupported()) {
            System.out.println("Notifications not supported, todo item closed: " + todoItemClosed.aggregateId().value());
            return;
        }

        TrayIcon icon = new TrayIcon(new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB), "Todo");
        try {
            SystemTray tray = SystemTray.getSystemTray();
            tray.add(icon);
            icon.displayMessage(
                    "Todo item closed",
                    "Item " + todoItemClosed.aggregateId().value() + " has been closed",
                    TrayIcon.MessageType.INFO);
            Thread.sleep(5_000);
            tray.remove(icon);
        } catch (AWTException e) {
            throw new IllegalStateException("Failed to show notification", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
