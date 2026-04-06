import { render, screen } from '@testing-library/react';
import { StatusBadge } from './StatusBadge';
import { describe, expect, it } from 'vitest';

describe('StatusBadge', () => {
  it('renders status text', () => {
    render(<StatusBadge status="SYNCED" />);
    expect(screen.getByText('synced')).toBeDefined();
  });
});
